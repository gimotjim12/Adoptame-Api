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
import mx.edu.unpa.adoptame.model.ImagenMascota;
import mx.edu.unpa.adoptame.model.ImagenMascotaDTO;
import mx.edu.unpa.adoptame.service.ImagenMascotaService;

@RestController
@RequestMapping("/imagenes-mascota")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ImagenMascotaController {

	private final ImagenMascotaService service;

	@GetMapping
	public ResponseEntity<List<ImagenMascota>> obtenerTodos() {
		return ResponseEntity.ok(service.obtenerTodos());
	}

	@GetMapping("/mascota/{idMascota}")
	public ResponseEntity<List<ImagenMascota>> obtenerPorMascota(@PathVariable("idMascota") Integer idMascota) {
		return ResponseEntity.ok(service.obtenerPorMascota(idMascota));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ImagenMascota> obtenerPorId(@PathVariable("id") Integer id) {
		return service.obtenerPorId(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<ImagenMascota> guardar(@RequestBody ImagenMascotaDTO dto) {
		return ResponseEntity.ok(service.guardar(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ImagenMascota> actualizar(
			@PathVariable("id") Integer id,
			@RequestBody ImagenMascotaDTO dto) {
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
