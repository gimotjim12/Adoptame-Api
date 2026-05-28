package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.CatTipoMascota;

public interface CatTipoMascotaService {

	List<CatTipoMascota> obtenerTodos();

	Optional<CatTipoMascota> obtenerPorId(Integer id);

	CatTipoMascota guardar(CatTipoMascota tipo);

	Optional<CatTipoMascota> actualizar(Integer id, CatTipoMascota tipo);

	void eliminar(Integer id);
}
