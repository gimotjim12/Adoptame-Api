package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.Mascota;
import mx.edu.unpa.adoptame.model.MascotaDTO;
import mx.edu.unpa.adoptame.model.MascotaPublicadaDTO;

public interface MascotaService {

	List<Mascota> obtenerTodos();

	List<MascotaPublicadaDTO> obtenerPublicadasPorDonador(Integer idUsuarioDonador);

	Optional<Mascota> obtenerPorId(Integer id);

	Mascota guardar(MascotaDTO dto);

	Optional<Mascota> actualizar(Integer id, MascotaDTO dto);

	void eliminar(Integer id);
}
