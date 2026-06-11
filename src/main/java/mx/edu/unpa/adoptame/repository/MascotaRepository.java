package mx.edu.unpa.adoptame.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.unpa.adoptame.model.Mascota;

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {

	List<Mascota> findByIdUsuarioDonadorOrderByFechaPublicacionDesc(Integer idUsuarioDonador);
}
