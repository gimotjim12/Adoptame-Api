package mx.edu.unpa.adoptame.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.Adopcion;
import mx.edu.unpa.adoptame.model.EstadoAdopcion;
import mx.edu.unpa.adoptame.model.EstadoSolicitud;
import mx.edu.unpa.adoptame.model.ImagenMascota;
import mx.edu.unpa.adoptame.model.Mascota;
import mx.edu.unpa.adoptame.model.MiSolicitudDTO;
import mx.edu.unpa.adoptame.model.SolicitanteDTO;
import mx.edu.unpa.adoptame.model.SolicitudAdopcion;
import mx.edu.unpa.adoptame.model.SolicitudAdopcionDTO;
import mx.edu.unpa.adoptame.model.Usuario;
import mx.edu.unpa.adoptame.repository.AdopcionRepository;
import mx.edu.unpa.adoptame.repository.CatTipoMascotaRepository;
import mx.edu.unpa.adoptame.repository.ImagenMascotaRepository;
import mx.edu.unpa.adoptame.repository.MascotaRepository;
import mx.edu.unpa.adoptame.repository.SolicitudAdopcionRepository;
import mx.edu.unpa.adoptame.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class SolicitudAdopcionServiceImpl implements SolicitudAdopcionService {

	private final SolicitudAdopcionRepository solicitudAdopcionRepository;
	private final MascotaRepository mascotaRepository;
	private final UsuarioRepository usuarioRepository;
	private final AdopcionRepository adopcionRepository;
	private final ImagenMascotaRepository imagenMascotaRepository;
	private final CatTipoMascotaRepository catTipoMascotaRepository;

	@Override
	public List<SolicitudAdopcion> obtenerTodos() {
		return solicitudAdopcionRepository.findAll();
	}

	@Override
	public List<SolicitudAdopcion> obtenerPorMascota(Integer idMascota) {
		return solicitudAdopcionRepository.findByIdMascotaOrderByFechaSolicitudDesc(idMascota);
	}

	@Override
	public Optional<SolicitudAdopcion> obtenerPorId(Integer id) {
		return solicitudAdopcionRepository.findById(id);
	}

	@Override
	public List<MiSolicitudDTO> obtenerPorSolicitante(Integer idUsuario) {
		List<SolicitudAdopcion> solicitudes = solicitudAdopcionRepository
			.findByIdUsuarioSolicitanteOrderByFechaSolicitudDesc(idUsuario);

		List<MiSolicitudDTO> resultado = new ArrayList<>();
		for (SolicitudAdopcion solicitud : solicitudes) {
			MiSolicitudDTO dto = new MiSolicitudDTO();
			dto.setIdSolicitud(solicitud.getIdSolicitud());
			dto.setIdMascota(solicitud.getIdMascota());
			dto.setMensaje(solicitud.getMensaje());
			dto.setEstadoSolicitud(solicitud.getEstadoSolicitud());
			dto.setFechaSolicitud(solicitud.getFechaSolicitud());

			Mascota mascota = mascotaRepository.findById(solicitud.getIdMascota()).orElse(null);
			if (mascota != null) {
				dto.setNombreMascota(mascota.getNombre());
				dto.setEstadoAdopcion(mascota.getEstadoAdopcion());
				dto.setDescripcionTipo(catTipoMascotaRepository
					.findById(mascota.getIdTipoMascota())
					.map(t -> t.getDescripcion())
					.orElse(null));
				dto.setUrlImagenPrincipal(obtenerUrlImagenPrincipal(mascota.getIdMascota()));

				Usuario donador = usuarioRepository.findById(mascota.getIdUsuarioDonador()).orElse(null);
				if (donador != null) {
					dto.setDonador(new SolicitanteDTO(
						donador.getIdUsuario(),
						donador.getNombre(),
						donador.getApellidoPaterno(),
						donador.getApellidoMaterno(),
						donador.getEmail(),
						donador.getTelefono()));
				}
			}
			resultado.add(dto);
		}
		return resultado;
	}

	private String obtenerUrlImagenPrincipal(Integer idMascota) {
		List<ImagenMascota> imagenes = imagenMascotaRepository.findByIdMascota(idMascota);
		if (imagenes.isEmpty()) {
			return null;
		}
		return imagenes.stream()
			.filter(img -> Boolean.TRUE.equals(img.getImagenPrincipal()))
			.map(ImagenMascota::getUrlImagen)
			.findFirst()
			.orElse(imagenes.get(0).getUrlImagen());
	}

	@Override
	@Transactional
	public Optional<SolicitudAdopcion> aprobar(Integer id) {
		return solicitudAdopcionRepository.findById(id).map(solicitud -> {
			solicitud.setEstadoSolicitud(EstadoSolicitud.APROBADA);
			solicitudAdopcionRepository.save(solicitud);

			Adopcion adopcion = new Adopcion();
			adopcion.setIdSolicitud(solicitud.getIdSolicitud());
			adopcion.setIdMascota(solicitud.getIdMascota());
			adopcion.setIdUsuarioAdoptante(solicitud.getIdUsuarioSolicitante());
			adopcionRepository.save(adopcion);

			mascotaRepository.findById(solicitud.getIdMascota()).ifPresent(mascota -> {
				mascota.setEstadoAdopcion(EstadoAdopcion.ADOPTADA);
				mascotaRepository.save(mascota);
			});

			// Las demás solicitudes pendientes de esta mascota se rechazan automáticamente
			solicitudAdopcionRepository
				.findByIdMascotaOrderByFechaSolicitudDesc(solicitud.getIdMascota()).stream()
				.filter(s -> !s.getIdSolicitud().equals(solicitud.getIdSolicitud()))
				.filter(s -> s.getEstadoSolicitud() == EstadoSolicitud.PENDIENTE)
				.forEach(s -> {
					s.setEstadoSolicitud(EstadoSolicitud.RECHAZADA);
					solicitudAdopcionRepository.save(s);
				});

			return solicitud;
		});
	}

	@Override
	public Optional<SolicitudAdopcion> rechazar(Integer id) {
		return solicitudAdopcionRepository.findById(id).map(solicitud -> {
			solicitud.setEstadoSolicitud(EstadoSolicitud.RECHAZADA);
			return solicitudAdopcionRepository.save(solicitud);
		});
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
