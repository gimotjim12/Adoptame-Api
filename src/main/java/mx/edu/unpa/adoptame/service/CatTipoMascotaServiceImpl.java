package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.CatTipoMascota;
import mx.edu.unpa.adoptame.repository.CatTipoMascotaRepository;

@Service
@RequiredArgsConstructor
public class CatTipoMascotaServiceImpl implements CatTipoMascotaService {

	private final CatTipoMascotaRepository catTipoMascotaRepository;

	@Override
	public List<CatTipoMascota> obtenerTodos() {
		return catTipoMascotaRepository.findAll();
	}

	@Override
	public Optional<CatTipoMascota> obtenerPorId(Integer id) {
		return catTipoMascotaRepository.findById(id);
	}

	@Override
	public CatTipoMascota guardar(CatTipoMascota tipo) {
		tipo.setIdTipoMascota(null);
		return catTipoMascotaRepository.save(tipo);
	}

	@Override
	public Optional<CatTipoMascota> actualizar(Integer id, CatTipoMascota datos) {
		return catTipoMascotaRepository.findById(id)
			.map(existente -> {
				existente.setDescripcion(datos.getDescripcion());
				if (datos.getActivo() != null) {
					existente.setActivo(datos.getActivo());
				}
				return catTipoMascotaRepository.save(existente);
			});
	}

	@Override
	public void eliminar(Integer id) {
		catTipoMascotaRepository.deleteById(id);
	}
}
