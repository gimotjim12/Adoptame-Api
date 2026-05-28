package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.ImagenMascota;
import mx.edu.unpa.adoptame.model.ImagenMascotaDTO;

public interface ImagenMascotaService {

	List<ImagenMascota> obtenerTodos();

	Optional<ImagenMascota> obtenerPorId(Integer id);

	List<ImagenMascota> obtenerPorMascota(Integer idMascota);

	ImagenMascota guardar(ImagenMascotaDTO dto);

	Optional<ImagenMascota> actualizar(Integer id, ImagenMascotaDTO dto);

	void eliminar(Integer id);
}
