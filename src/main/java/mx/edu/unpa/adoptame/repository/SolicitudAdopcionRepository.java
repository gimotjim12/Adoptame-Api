package mx.edu.unpa.adoptame.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.unpa.adoptame.model.SolicitudAdopcion;

public interface SolicitudAdopcionRepository extends JpaRepository<SolicitudAdopcion, Integer> {

	List<SolicitudAdopcion> findByIdMascotaOrderByFechaSolicitudDesc(Integer idMascota);

	List<SolicitudAdopcion> findByIdMascotaInOrderByFechaSolicitudDesc(List<Integer> idMascotas);

	List<SolicitudAdopcion> findByIdUsuarioSolicitanteOrderByFechaSolicitudDesc(Integer idUsuarioSolicitante);
}
