package mx.edu.unpa.adoptame.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.Mascota;
import mx.edu.unpa.adoptame.model.MascotaDTO;
import mx.edu.unpa.adoptame.model.MascotaPublicadaDTO;
import mx.edu.unpa.adoptame.service.MascotaService;

@RestController
@RequestMapping("/mascotas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MascotaController {

	private final MascotaService service;

	@GetMapping
	public ResponseEntity<List<Mascota>> obtenerTodos() {
		return ResponseEntity.ok(service.obtenerTodos());
	}

	@GetMapping("/donador/{idUsuarioDonador}")
	public ResponseEntity<List<MascotaPublicadaDTO>> obtenerPublicadasPorDonador(
			@PathVariable("idUsuarioDonador") Integer idUsuarioDonador) {
		return ResponseEntity.ok(service.obtenerPublicadasPorDonador(idUsuarioDonador));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Mascota> obtenerPorId(@PathVariable("id") Integer id) {
		return service.obtenerPorId(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Mascota> guardar(@RequestBody MascotaDTO dto) {
		return ResponseEntity.ok(service.guardar(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Mascota> actualizar(
			@PathVariable("id") Integer id,
			@RequestBody MascotaDTO dto) {
		return service.actualizar(id, dto)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable("id") Integer id) {
		service.eliminar(id);
		return ResponseEntity.noContent().build();
	}
}
