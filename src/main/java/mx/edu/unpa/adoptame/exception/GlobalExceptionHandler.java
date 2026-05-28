package mx.edu.unpa.adoptame.exception;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> handleArgumentoInvalido(IllegalArgumentException ex) {
		String mensaje = ex.getMessage() != null ? ex.getMessage() : "Datos inválidos";
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
			.body(Map.of("error", mensaje));
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> handleIntegridad(DataIntegrityViolationException ex) {
		String mensaje = "No se puede eliminar o actualizar porque otros registros lo usan. "
			+ "Borra primero adopciones, solicitudes, mascotas o imágenes relacionadas.";
		if (ex.getMessage() != null && ex.getMessage().contains("fk_adopcion_usuario")) {
			mensaje = "No se puede eliminar el usuario porque tiene adopciones registradas.";
		} else if (ex.getMessage() != null && ex.getMessage().contains("fk_mascota_usuario")) {
			mensaje = "No se puede eliminar el usuario porque tiene mascotas publicadas.";
		} else if (ex.getMessage() != null && ex.getMessage().contains("fk_solicitud_usuario")) {
			mensaje = "No se puede eliminar el usuario porque tiene solicitudes de adopción.";
		}
		return ResponseEntity.status(HttpStatus.CONFLICT)
			.body(Map.of("error", mensaje));
	}
}
