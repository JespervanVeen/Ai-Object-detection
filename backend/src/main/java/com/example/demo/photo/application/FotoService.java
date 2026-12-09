package com.example.demo.photo.application;

import com.example.demo.photo.application.dto.FotoDTO;
import com.example.demo.photo.data.FotoRepository;
import com.example.demo.photo.domain.Foto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FotoService {

    private final FotoRepository fotoRepository;

    public FotoService(FotoRepository fotoRepository) {
        this.fotoRepository = fotoRepository;
    }

    @Transactional(readOnly = true)
    public List<FotoDTO> getFotos() {
        return fotoRepository.findAll().stream()
                .map(foto -> new FotoDTO(foto.getId(), foto.getUrl()))
                .toList();
    }

    public FotoDTO addFoto(String url) {
        Foto foto = fotoRepository.save(new Foto(url));
        return new FotoDTO(foto.getId(), foto.getUrl());
    }
}
