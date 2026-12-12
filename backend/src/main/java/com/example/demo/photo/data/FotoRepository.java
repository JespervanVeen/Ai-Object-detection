package com.example.demo.photo.data;

import com.example.demo.photo.domain.Foto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FotoRepository extends JpaRepository<Foto, Long> {
    boolean existsByUrl(String url);
}
