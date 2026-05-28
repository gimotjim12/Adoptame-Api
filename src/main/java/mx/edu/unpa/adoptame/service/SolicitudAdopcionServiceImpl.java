package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.EstadoSolicitud;
import mx.edu.unpa.adoptame.model.SolicitudAdopcion;
import mx.edu.unpa.adoptame.model.SolicitudAdopcionDTO;
import mx.edu.unpa.adoptame.repository.MascotaRepository;
import mx.edu.unpa.adoptame.repository.SolicitudAdopcionRepository;
import mx.edu.unpa.adoptame.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class SolicitudAdopcionServiceImpl implements SolicitudAdopcionService {

	private final SolicitudAdopcionRepository solicitudAdopcionRepository;
	private final MascotaRepository mascotaRepository;
	private final UsuarioRepository usuarioRepository;

	@Override
	public List<SolicitudAdopcion> obtenerTodos() {
		return solicitudAdopcionRepository.findAll();
	}

	@Override
	public Optional<SolicitudAdopcion> obtenerPorId(Integer id) {
		return solicitudAdopcionRepository.findById(id);
	}

	@Override
	public SolicitudAdopcion guardar(SolicitudAdopcionDTO dto) {
		SolicitudAdopcion solicitud = mapToEntity(new SolicitudAdopcion(), dto);
		solicitud.setIdSolicitud(null);
		return solicitudAdopcionRepository.save(solicitud);
	}

	@Override
	public Optional<SolicitudAdopcion> actualizar(Integer id, SolicitudAdopcionDTO dto) {
		return solicitudAdopcionRepository.findById(id)
			.map(existente -> solicitudAdopcionRepository.save(mapToEntity(existente, dto)));
	}

	@Override
	public void eliminar(Integer id) {
		solicitudAdopcionRepository.deleteById(id);
	}

	private SolicitudAdopcion mapToEntity(SolicitudAdopcion solicitud, SolicitudAdopcionDTO dto) {
		if (!mascotaRepository.existsById(dto.getIdMascota())) {
			throw new RuntimeException("Mascota no encontrada con id: " + dto.getIdMascota());
		}
		if (!usuarioRepository.existsById(dto.getIdUsuarioSolicitante())) {
			throw new RuntimeException("Usuario solicitante no encontrado con id: " + dto.getIdUsuarioSolicitante());
		}

		solicitud.setIdMascota(dto.getIdMascota());
		solicitud.setIdUsuarioSolicitante(dto.getIdUsuarioSolicitante());
		solicitud.setMensaje(dto.getMensaje());
		if (dto.getEstadoSolicitud() != null) {
			solicitud.setEstadoSolicitud(dto.getEstadoSolicitud());
		} else if (solicitud.getEstadoSolicitud() == null) {
			solicitud.setEstadoSolicitud(EstadoSolicitud.PENDIENTE);
		}
		return solicitud;
	}
}
