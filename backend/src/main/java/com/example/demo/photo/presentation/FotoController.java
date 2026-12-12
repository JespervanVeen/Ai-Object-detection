package com.example.demo.photo.presentation;

import com.example.demo.photo.application.FotoService;
import com.example.demo.photo.application.dto.FotoDTO;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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

    @GetMapping(value = "/{id}/detectie", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> detecteerFoto(@PathVariable Long id) {
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(fotoService.detecteer(id));
    }
}
