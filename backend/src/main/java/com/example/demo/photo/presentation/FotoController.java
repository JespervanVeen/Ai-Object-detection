package com.example.demo.photo.presentation;

import com.example.demo.photo.application.FotoService;
import com.example.demo.photo.application.dto.FotoDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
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

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FotoDTO addFoto(@RequestBody CreateFotoRequest request) {
        return fotoService.addFoto(request.url());
    }

    public record CreateFotoRequest(String url) {
    }
}
