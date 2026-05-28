package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import mx.edu.unpa.adoptame.model.Usuario;

public interface UsuarioService {

	List<Usuario> obtenerTodos();

	Optional<Usuario> obtenerPorId(Integer id);

	Optional<Usuario> obtenerPorEmail(String email);

	Optional<Usuario> login(String email, String password);

	Usuario guardar(Usuario usuario);

	Optional<Usuario> actualizar(Integer id, Usuario usuario);

	void eliminar(Integer id);
}
