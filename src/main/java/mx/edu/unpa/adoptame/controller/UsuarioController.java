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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.LoginRequest;
import mx.edu.unpa.adoptame.model.Usuario;
import mx.edu.unpa.adoptame.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UsuarioController {

	private final UsuarioService service;

	@GetMapping
	public ResponseEntity<List<Usuario>> obtenerTodos() {
		return ResponseEntity.ok(service.obtenerTodos());
	}

	@GetMapping("/email")
	public ResponseEntity<Usuario> obtenerPorEmail(@RequestParam("email") String email) {
		return service.obtenerPorEmail(email)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Usuario> obtenerPorId(@PathVariable("id") Integer id) {
		return service.obtenerPorId(id)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping("/login")
	public ResponseEntity<Usuario> login(@RequestBody LoginRequest request) {
		return service.login(request.getEmail(), request.getPassword())
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.status(401).build());
	}

	@PostMapping
	public ResponseEntity<Usuario> guardar(@RequestBody Usuario usuario) {
		return ResponseEntity.ok(service.guardar(usuario));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Usuario> actualizar(
			@PathVariable("id") Integer id,
			@RequestBody Usuario usuario) {
		return service.actualizar(id, usuario)
			.map(ResponseEntity::ok)
			.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable("id") Integer id) {
		service.eliminar(id);
		return ResponseEntity.noContent().build();
	}
}
