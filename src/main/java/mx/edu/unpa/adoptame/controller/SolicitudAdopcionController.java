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
import mx.edu.unpa.adoptame.model.MiSolicitudDTO;
import mx.edu.unpa.adoptame.model.SolicitudAdopcion;
import mx.edu.unpa.adoptame.model.SolicitudAdopcionDTO;
import mx.edu.unpa.adoptame.service.SolicitudAdopcionService;

@RestController
@RequestMapping("/solicitudes-adopcion")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class SolicitudAdopcionController {

	private final SolicitudAdopcionService service;

	@GetMapping
	public ResponseEntity<List<SolicitudAdopcion>> obtenerTodos() {
		return ResponseEntity.ok(service.obtenerTodos());
	}

	@GetMapping("/mascota/{idMascota}")
	public ResponseEntity<List<SolicitudAdopcion>> obtenerPorMascota(
			@PathVariable("idMascota") Integer idMascota) {
		return ResponseEntity.ok(service.obtenerPorMascota(idMascota));
	}

	@GetMapping("/solicitante/{idUsuario}")
	public ResponseEntity<List<MiSolicitudDTO>> obtenerPorSolicitante(
			@PathVariable("idUsuario") Integer idUsuario) {
		return ResponseEntity.ok(service.obtenerPorSolicitante(idUsuario));
	}

	@PutMapping("/{id}/aprobar")
	public ResponseEntity<SolicitudAdopcion> aprobar(@PathVariable("id") Integer id) {
		return service.aprobar(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}/rechazar")
	public ResponseEntity<SolicitudAdopcion> rechazar(@PathVariable("id") Integer id) {
		return service.rechazar(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/{id}")
	public ResponseEntity<SolicitudAdopcion> obtenerPorId(@PathVariable("id") Integer id) {
		return service.obtenerPorId(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<SolicitudAdopcion> guardar(@RequestBody SolicitudAdopcionDTO dto) {
		return ResponseEntity.ok(service.guardar(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<SolicitudAdopcion> actualizar(
			@PathVariable("id") Integer id,
			@RequestBody SolicitudAdopcionDTO dto) {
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
