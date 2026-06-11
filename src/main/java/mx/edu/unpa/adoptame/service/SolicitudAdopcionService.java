package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.MiSolicitudDTO;
import mx.edu.unpa.adoptame.model.SolicitudAdopcion;
import mx.edu.unpa.adoptame.model.SolicitudAdopcionDTO;

public interface SolicitudAdopcionService {

	List<SolicitudAdopcion> obtenerTodos();

	List<SolicitudAdopcion> obtenerPorMascota(Integer idMascota);

	List<MiSolicitudDTO> obtenerPorSolicitante(Integer idUsuario);

	Optional<SolicitudAdopcion> aprobar(Integer id);

	Optional<SolicitudAdopcion> rechazar(Integer id);

	Optional<SolicitudAdopcion> obtenerPorId(Integer id);

	SolicitudAdopcion guardar(SolicitudAdopcionDTO dto);

	Optional<SolicitudAdopcion> actualizar(Integer id, SolicitudAdopcionDTO dto);

	void eliminar(Integer id);
}
