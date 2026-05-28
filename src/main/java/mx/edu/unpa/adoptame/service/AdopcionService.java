package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.Adopcion;
import mx.edu.unpa.adoptame.model.AdopcionDTO;

public interface AdopcionService {

	List<Adopcion> obtenerTodos();

	Optional<Adopcion> obtenerPorId(Integer id);

	Adopcion guardar(AdopcionDTO dto);

	Optional<Adopcion> actualizar(Integer id, AdopcionDTO dto);

	void eliminar(Integer id);
}
