package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.SolicitudAdopcion;
import mx.edu.unpa.adoptame.model.SolicitudAdopcionDTO;

public interface SolicitudAdopcionService {

	List<SolicitudAdopcion> obtenerTodos();

	Optional<SolicitudAdopcion> obtenerPorId(Integer id);

	SolicitudAdopcion guardar(SolicitudAdopcionDTO dto);

	Optional<SolicitudAdopcion> actualizar(Integer id, SolicitudAdopcionDTO dto);

	void eliminar(Integer id);
}
