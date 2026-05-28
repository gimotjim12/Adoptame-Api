package mx.edu.unpa.adoptame.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.unpa.adoptame.model.SolicitudAdopcion;

public interface SolicitudAdopcionRepository extends JpaRepository<SolicitudAdopcion, Integer> {
}
