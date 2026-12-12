package com.example.demo;

import com.example.demo.photo.data.FotoRepository;
import com.example.demo.photo.domain.Foto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner laadDemoFotos(FotoRepository fotoRepository) {
		return args -> {
			List<String> urls = List.of(
					"/images/000000002153.jpg",
					"/images/000000002473.jpg",
					"/images/000000002685.jpg",
					"/images/000000003934.jpg",
					"/images/000000005001.jpg",
					"/images/000000082085.jpg",
					"/images/000000082688.jpg",
					"/images/000000088848.jpg",
					"/images/000000088951.jpg",
					"/images/000000088970.jpg"
			);

			for (String url : urls) {
				if (!fotoRepository.existsByUrl(url)) {
					fotoRepository.save(new Foto(url));
				}
			}
		};
	}

}
