package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.ImagenMascota;
import mx.edu.unpa.adoptame.model.ImagenMascotaDTO;
import mx.edu.unpa.adoptame.repository.ImagenMascotaRepository;
import mx.edu.unpa.adoptame.repository.MascotaRepository;

@Service
@RequiredArgsConstructor
public class ImagenMascotaServiceImpl implements ImagenMascotaService {

	private final ImagenMascotaRepository imagenMascotaRepository;
	private final MascotaRepository mascotaRepository;

	@Override
	public List<ImagenMascota> obtenerTodos() {
		return imagenMascotaRepository.findAll();
	}

	@Override
	public Optional<ImagenMascota> obtenerPorId(Integer id) {
		return imagenMascotaRepository.findById(id);
	}

	@Override
	public List<ImagenMascota> obtenerPorMascota(Integer idMascota) {
		return imagenMascotaRepository.findByIdMascota(idMascota);
	}

	@Override
	public ImagenMascota guardar(ImagenMascotaDTO dto) {
		ImagenMascota imagen = mapToEntity(new ImagenMascota(), dto);
		imagen.setIdImagen(null);
		return imagenMascotaRepository.save(imagen);
	}

	@Override
	public Optional<ImagenMascota> actualizar(Integer id, ImagenMascotaDTO dto) {
		return imagenMascotaRepository.findById(id)
			.map(existente -> imagenMascotaRepository.save(mapToEntity(existente, dto)));
	}

	@Override
	public void eliminar(Integer id) {
		imagenMascotaRepository.deleteById(id);
	}

	private ImagenMascota mapToEntity(ImagenMascota imagen, ImagenMascotaDTO dto) {
		if (!mascotaRepository.existsById(dto.getIdMascota())) {
			throw new RuntimeException("Mascota no encontrada con id: " + dto.getIdMascota());
		}
		imagen.setIdMascota(dto.getIdMascota());
		imagen.setUrlImagen(dto.getUrlImagen());
		if (dto.getImagenPrincipal() != null) {
			imagen.setImagenPrincipal(dto.getImagenPrincipal());
		}
		return imagen;
	}
}
