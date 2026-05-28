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
import mx.edu.unpa.adoptame.model.CatTipoMascota;
import mx.edu.unpa.adoptame.service.CatTipoMascotaService;

@RestController
@RequestMapping("/tipos-mascota")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CatTipoMascotaController {

	private final CatTipoMascotaService service;

	@GetMapping
	public ResponseEntity<List<CatTipoMascota>> obtenerTodos() {
		return ResponseEntity.ok(service.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<CatTipoMascota> obtenerPorId(@PathVariable("id") Integer id) {
		return service.obtenerPorId(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<CatTipoMascota> guardar(@RequestBody CatTipoMascota tipo) {
		return ResponseEntity.ok(service.guardar(tipo));
	}

	@PutMapping("/{id}")
	public ResponseEntity<CatTipoMascota> actualizar(
			@PathVariable("id") Integer id,
			@RequestBody CatTipoMascota tipo) {
		return service.actualizar(id, tipo)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable("id") Integer id) {
		service.eliminar(id);
		return ResponseEntity.noContent().build();
	}
}
