package mx.edu.unpa.adoptame.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.CatTipoMascota;
import mx.edu.unpa.adoptame.model.EstadoAdopcion;
import mx.edu.unpa.adoptame.model.ImagenMascota;
import mx.edu.unpa.adoptame.model.Mascota;
import mx.edu.unpa.adoptame.model.MascotaDTO;
import mx.edu.unpa.adoptame.model.MascotaPublicadaDTO;
import mx.edu.unpa.adoptame.model.SolicitanteDTO;
import mx.edu.unpa.adoptame.model.SolicitudAdopcion;
import mx.edu.unpa.adoptame.model.SolicitudDetalleDTO;
import mx.edu.unpa.adoptame.model.Usuario;
import mx.edu.unpa.adoptame.repository.CatTipoMascotaRepository;
import mx.edu.unpa.adoptame.repository.ImagenMascotaRepository;
import mx.edu.unpa.adoptame.repository.MascotaRepository;
import mx.edu.unpa.adoptame.repository.SolicitudAdopcionRepository;
import mx.edu.unpa.adoptame.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class MascotaServiceImpl implements MascotaService {

	private final MascotaRepository mascotaRepository;
	private final UsuarioRepository usuarioRepository;
	private final CatTipoMascotaRepository catTipoMascotaRepository;
	private final SolicitudAdopcionRepository solicitudAdopcionRepository;
	private final ImagenMascotaRepository imagenMascotaRepository;

	@Override
	public List<Mascota> obtenerTodos() {
		return mascotaRepository.findAll();
	}

	@Override
	public List<MascotaPublicadaDTO> obtenerPublicadasPorDonador(Integer idUsuarioDonador) {
		if (!usuarioRepository.existsById(idUsuarioDonador)) {
			throw new RuntimeException("Usuario no encontrado con id: " + idUsuarioDonador);
		}

		List<Mascota> mascotas = mascotaRepository.findByIdUsuarioDonadorOrderByFechaPublicacionDesc(idUsuarioDonador);
		if (mascotas.isEmpty()) {
			return Collections.emptyList();
		}

		Map<Integer, String> tiposPorId = catTipoMascotaRepository.findAll().stream()
			.collect(Collectors.toMap(CatTipoMascota::getIdTipoMascota, CatTipoMascota::getDescripcion));

		List<Integer> idsMascotas = mascotas.stream()
			.map(Mascota::getIdMascota)
			.toList();

		Map<Integer, List<SolicitudAdopcion>> solicitudesPorMascota = solicitudAdopcionRepository
			.findByIdMascotaInOrderByFechaSolicitudDesc(idsMascotas).stream()
			.collect(Collectors.groupingBy(SolicitudAdopcion::getIdMascota));

		Map<Integer, Usuario> usuariosPorId = usuarioRepository.findAll().stream()
			.collect(Collectors.toMap(Usuario::getIdUsuario, u -> u));

		List<MascotaPublicadaDTO> resultado = new ArrayList<>();
		for (Mascota mascota : mascotas) {
			MascotaPublicadaDTO dto = new MascotaPublicadaDTO();
			dto.setIdMascota(mascota.getIdMascota());
			dto.setIdUsuarioDonador(mascota.getIdUsuarioDonador());
			dto.setIdTipoMascota(mascota.getIdTipoMascota());
			dto.setDescripcionTipo(tiposPorId.get(mascota.getIdTipoMascota()));
			dto.setNombre(mascota.getNombre());
			dto.setRaza(mascota.getRaza());
			dto.setSexo(mascota.getSexo());
			dto.setEdadAproximada(mascota.getEdadAproximada());
			dto.setDescripcion(mascota.getDescripcion());
			dto.setEstadoAdopcion(mascota.getEstadoAdopcion());
			dto.setActivo(mascota.getActivo());
			dto.setFechaPublicacion(mascota.getFechaPublicacion());
			dto.setUrlImagenPrincipal(obtenerUrlImagenPrincipal(mascota.getIdMascota()));

			List<SolicitudDetalleDTO> solicitudes = solicitudesPorMascota
				.getOrDefault(mascota.getIdMascota(), Collections.emptyList())
				.stream()
				.map(s -> mapSolicitud(s, usuariosPorId))
				.toList();

			dto.setSolicitudes(solicitudes);
			dto.setTotalSolicitudes(solicitudes.size());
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

	private SolicitudDetalleDTO mapSolicitud(SolicitudAdopcion solicitud, Map<Integer, Usuario> usuariosPorId) {
		SolicitudDetalleDTO dto = new SolicitudDetalleDTO();
		dto.setIdSolicitud(solicitud.getIdSolicitud());
		dto.setIdMascota(solicitud.getIdMascota());
		dto.setMensaje(solicitud.getMensaje());
		dto.setEstadoSolicitud(solicitud.getEstadoSolicitud());
		dto.setFechaSolicitud(solicitud.getFechaSolicitud());

		Usuario solicitante = usuariosPorId.get(solicitud.getIdUsuarioSolicitante());
		if (solicitante != null) {
			dto.setSolicitante(new SolicitanteDTO(
				solicitante.getIdUsuario(),
				solicitante.getNombre(),
				solicitante.getApellidoPaterno(),
				solicitante.getApellidoMaterno(),
				solicitante.getEmail(),
				solicitante.getTelefono()));
		}
		return dto;
	}

	@Override
	public Optional<Mascota> obtenerPorId(Integer id) {
		return mascotaRepository.findById(id);
	}

	@Override
	public Mascota guardar(MascotaDTO dto) {
		Mascota mascota = mapToEntity(new Mascota(), dto);
		mascota.setIdMascota(null);
		return mascotaRepository.save(mascota);
	}

	@Override
	public Optional<Mascota> actualizar(Integer id, MascotaDTO dto) {
		return mascotaRepository.findById(id)
			.map(existente -> mascotaRepository.save(mapToEntity(existente, dto)));
	}

	@Override
	public void eliminar(Integer id) {
		mascotaRepository.deleteById(id);
	}

	private Mascota mapToEntity(Mascota mascota, MascotaDTO dto) {
		if (!usuarioRepository.existsById(dto.getIdUsuarioDonador())) {
			throw new RuntimeException("Usuario donador no encontrado con id: " + dto.getIdUsuarioDonador());
		}
		if (!catTipoMascotaRepository.existsById(dto.getIdTipoMascota())) {
			throw new RuntimeException("Tipo de mascota no encontrado con id: " + dto.getIdTipoMascota());
		}

		mascota.setIdUsuarioDonador(dto.getIdUsuarioDonador());
		mascota.setIdTipoMascota(dto.getIdTipoMascota());
		mascota.setNombre(dto.getNombre());
		mascota.setRaza(dto.getRaza());
		mascota.setSexo(dto.getSexo());
		mascota.setEdadAproximada(dto.getEdadAproximada());
		mascota.setDescripcion(dto.getDescripcion());
		if (dto.getEstadoAdopcion() != null) {
			mascota.setEstadoAdopcion(dto.getEstadoAdopcion());
		} else if (mascota.getEstadoAdopcion() == null) {
			mascota.setEstadoAdopcion(EstadoAdopcion.DISPONIBLE);
		}
		if (dto.getActivo() != null) {
			mascota.setActivo(dto.getActivo());
		}
		return mascota;
	}
}
