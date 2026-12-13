package com.example.demo.photo.application;

import com.example.demo.photo.application.dto.FotoDTO;
import com.example.demo.photo.application.dto.DetectieDTO;
import com.example.demo.photo.data.FotoRepository;
import com.example.demo.photo.domain.Foto;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Service
@Transactional
public class FotoService {

    private static final long YOLO_TIMEOUT_SECONDS = 300;

    private final FotoRepository fotoRepository;
    private final String pythonExecutable;
    private final Path pythonScript;
    private final Path imagesDirectory;
    private final ExecutorService detectieUitvoerder = Executors.newFixedThreadPool(2);
    private final ConcurrentHashMap<UUID, CompletableFuture<byte[]>> detecties = new ConcurrentHashMap<>();

    public FotoService(
            FotoRepository fotoRepository,
            @Value("${app.python.executable:python}") String pythonExecutable,
            @Value("${app.python.script:../yolohardcoded.py}") String pythonScript,
            @Value("${app.images-directory:src/main/resources/static/images}") String imagesDirectory) {
        this.fotoRepository = fotoRepository;
        this.pythonExecutable = pythonExecutable;
        this.pythonScript = Path.of(pythonScript).toAbsolutePath().normalize();
        this.imagesDirectory = Path.of(imagesDirectory).toAbsolutePath().normalize();
    }

    @Transactional(readOnly = true)
    public List<FotoDTO> getFotos() {
        return fotoRepository.findAll().stream()
                .map(foto -> new FotoDTO(foto.getId(), foto.getUrl()))
                .toList();
    }

    @Transactional(readOnly = true)
    public DetectieDTO startDetectie(Long id) {
        Foto foto = fotoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Foto niet gevonden."));
        Path fotoPad = imagesDirectory.resolve(Path.of(foto.getUrl()).getFileName()).normalize();
        if (!fotoPad.startsWith(imagesDirectory) || !Files.isRegularFile(fotoPad)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Afbeelding niet gevonden.");
        }

        UUID taakId = UUID.randomUUID();
        CompletableFuture<byte[]> resultaat = CompletableFuture.supplyAsync(
                () -> voerDetectieUit(fotoPad), detectieUitvoerder);
        detecties.put(taakId, resultaat);
        return new DetectieDTO(taakId, "BEZIG");
    }

    public DetectieDTO getDetectieStatus(UUID taakId) {
        CompletableFuture<byte[]> resultaat = haalTaakOp(taakId);
        String status = "BEZIG";
        if (resultaat.isCompletedExceptionally()) {
            status = "MISLUKT";
            detecties.remove(taakId);
        } else if (resultaat.isDone()) {
            status = "KLAAR";
        }
        return new DetectieDTO(taakId, status);
    }

    public byte[] getDetectieResultaat(UUID taakId) {
        CompletableFuture<byte[]> resultaat = haalTaakOp(taakId);
        if (!resultaat.isDone()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "YOLO is nog bezig.");
        }
        if (resultaat.isCompletedExceptionally()) {
            detecties.remove(taakId);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "YOLO kon de foto niet verwerken.");
        }

        try {
            byte[] afbeelding = resultaat.join();
            detecties.remove(taakId);
            return afbeelding;
        } catch (CompletionException fout) {
            detecties.remove(taakId);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "YOLO kon de foto niet verwerken.", fout);
        }
    }

    private CompletableFuture<byte[]> haalTaakOp(UUID taakId) {
        CompletableFuture<byte[]> resultaat = detecties.get(taakId);
        if (resultaat == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Detectietaak niet gevonden.");
        }
        return resultaat;
    }

    private byte[] voerDetectieUit(Path fotoPad) {
        Path resultaatPad = null;
        try {
            resultaatPad = Files.createTempFile("yolo-resultaat-", ".jpg");
            Process proces = new ProcessBuilder(
                    pythonExecutable,
                    pythonScript.toString(),
                    fotoPad.toString(),
                    resultaatPad.toString())
                    .redirectErrorStream(true)
                    .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                    .start();

            if (!proces.waitFor(YOLO_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                proces.destroyForcibly();
                throw new ResponseStatusException(HttpStatus.GATEWAY_TIMEOUT, "YOLO duurt te lang.");
            }
            if (proces.exitValue() != 0 || !Files.isRegularFile(resultaatPad)) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "YOLO kon de foto niet verwerken.");
            }

            return Files.readAllBytes(resultaatPad);
        } catch (IOException fout) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "YOLO kon niet worden gestart.", fout);
        } catch (InterruptedException fout) {
            Thread.currentThread().interrupt();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "YOLO is onderbroken.", fout);
        } finally {
            if (resultaatPad != null) {
                try {
                    Files.deleteIfExists(resultaatPad);
                } catch (IOException ignored) {
                }
            }
        }
    }

    @PreDestroy
    public void stopDetectieUitvoerder() {
        detectieUitvoerder.shutdownNow();
    }

}
