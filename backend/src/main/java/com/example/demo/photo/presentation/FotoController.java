package com.example.demo.photo.presentation;

import com.example.demo.photo.application.FotoService;
import com.example.demo.photo.application.dto.FotoDTO;
import com.example.demo.photo.application.dto.DetectieDTO;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/fotos")
public class FotoController {

    private final FotoService fotoService;

    public FotoController(FotoService fotoService) {
        this.fotoService = fotoService;
    }

    @GetMapping
    public List<FotoDTO> getFotos() {
        return fotoService.getFotos();
    }

    @PostMapping("/{id}/detectie")
    public ResponseEntity<DetectieDTO> startDetectie(@PathVariable Long id) {
        DetectieDTO taak = fotoService.startDetectie(id);
        return ResponseEntity.accepted().body(taak);
    }

    @GetMapping("/detecties/{taakId}")
    public DetectieDTO getDetectieStatus(@PathVariable UUID taakId) {
        return fotoService.getDetectieStatus(taakId);
    }

    @GetMapping(value = "/detecties/{taakId}/resultaat", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getDetectieResultaat(@PathVariable UUID taakId) {
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(fotoService.getDetectieResultaat(taakId));
    }
}
