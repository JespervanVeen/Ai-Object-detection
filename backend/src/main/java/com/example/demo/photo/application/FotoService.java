package com.example.demo.photo.application;

import com.example.demo.photo.application.dto.FotoDTO;
import com.example.demo.photo.data.FotoRepository;
import com.example.demo.photo.domain.Foto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@Transactional
public class FotoService {

    private static final long YOLO_TIMEOUT_SECONDS = 300;

    private final FotoRepository fotoRepository;
    private final String pythonExecutable;
    private final Path pythonScript;
    private final Path imagesDirectory;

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
    public byte[] detecteer(Long id) {
        Foto foto = fotoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Foto niet gevonden."));
        Path fotoPad = imagesDirectory.resolve(Path.of(foto.getUrl()).getFileName()).normalize();
        if (!fotoPad.startsWith(imagesDirectory) || !Files.isRegularFile(fotoPad)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Afbeelding niet gevonden.");
        }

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

}
