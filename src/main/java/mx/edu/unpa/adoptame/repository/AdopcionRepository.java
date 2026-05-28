package mx.edu.unpa.adoptame.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.unpa.adoptame.model.Adopcion;

public interface AdopcionRepository extends JpaRepository<Adopcion, Integer> {
}
