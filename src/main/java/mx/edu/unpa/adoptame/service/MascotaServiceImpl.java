package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.EstadoAdopcion;
import mx.edu.unpa.adoptame.model.Mascota;
import mx.edu.unpa.adoptame.model.MascotaDTO;
import mx.edu.unpa.adoptame.repository.CatTipoMascotaRepository;
import mx.edu.unpa.adoptame.repository.MascotaRepository;
import mx.edu.unpa.adoptame.repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class MascotaServiceImpl implements MascotaService {

	private final MascotaRepository mascotaRepository;
	private final UsuarioRepository usuarioRepository;
	private final CatTipoMascotaRepository catTipoMascotaRepository;

	@Override
	public List<Mascota> obtenerTodos() {
		return mascotaRepository.findAll();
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
