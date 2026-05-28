package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.Adopcion;
import mx.edu.unpa.adoptame.model.AdopcionDTO;
import mx.edu.unpa.adoptame.repository.AdopcionRepository;
import mx.edu.unpa.adoptame.repository.MascotaRepository;
import mx.edu.unpa.adoptame.repository.SolicitudAdopcionRepository;
import mx.edu.unpa.adoptame.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class AdopcionServiceImpl implements AdopcionService {

	private final AdopcionRepository adopcionRepository;
	private final SolicitudAdopcionRepository solicitudAdopcionRepository;
	private final MascotaRepository mascotaRepository;
	private final UsuarioRepository usuarioRepository;

	@Override
	public List<Adopcion> obtenerTodos() {
		return adopcionRepository.findAll();
	}

	@Override
	public Optional<Adopcion> obtenerPorId(Integer id) {
		return adopcionRepository.findById(id);
	}

	@Override
	public Adopcion guardar(AdopcionDTO dto) {
		Adopcion adopcion = mapToEntity(new Adopcion(), dto);
		adopcion.setIdAdopcion(null);
		return adopcionRepository.save(adopcion);
	}

	@Override
	public Optional<Adopcion> actualizar(Integer id, AdopcionDTO dto) {
		return adopcionRepository.findById(id)
			.map(existente -> adopcionRepository.save(mapToEntity(existente, dto)));
	}

	@Override
	public void eliminar(Integer id) {
		adopcionRepository.deleteById(id);
	}

	private Adopcion mapToEntity(Adopcion adopcion, AdopcionDTO dto) {
		if (!solicitudAdopcionRepository.existsById(dto.getIdSolicitud())) {
			throw new RuntimeException("Solicitud no encontrada con id: " + dto.getIdSolicitud());
		}
		if (!mascotaRepository.existsById(dto.getIdMascota())) {
			throw new RuntimeException("Mascota no encontrada con id: " + dto.getIdMascota());
		}
		if (!usuarioRepository.existsById(dto.getIdUsuarioAdoptante())) {
			throw new RuntimeException("Usuario adoptante no encontrado con id: " + dto.getIdUsuarioAdoptante());
		}

		adopcion.setIdSolicitud(dto.getIdSolicitud());
		adopcion.setIdMascota(dto.getIdMascota());
		adopcion.setIdUsuarioAdoptante(dto.getIdUsuarioAdoptante());
		adopcion.setObservaciones(dto.getObservaciones());
		return adopcion;
	}
}
