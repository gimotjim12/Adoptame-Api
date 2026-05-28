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
import mx.edu.unpa.adoptame.model.Adopcion;
import mx.edu.unpa.adoptame.model.AdopcionDTO;
import mx.edu.unpa.adoptame.service.AdopcionService;

@RestController
@RequestMapping("/adopciones")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AdopcionController {

	private final AdopcionService service;

	@GetMapping
	public ResponseEntity<List<Adopcion>> obtenerTodos() {
		return ResponseEntity.ok(service.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Adopcion> obtenerPorId(@PathVariable("id") Integer id) {
		return service.obtenerPorId(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Adopcion> guardar(@RequestBody AdopcionDTO dto) {
		return ResponseEntity.ok(service.guardar(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Adopcion> actualizar(
			@PathVariable("id") Integer id,
			@RequestBody AdopcionDTO dto) {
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
