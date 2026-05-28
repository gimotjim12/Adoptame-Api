package mx.edu.unpa.adoptame.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.unpa.adoptame.model.ImagenMascota;

public interface ImagenMascotaRepository extends JpaRepository<ImagenMascota, Integer> {

	java.util.List<ImagenMascota> findByIdMascota(Integer idMascota);
}
