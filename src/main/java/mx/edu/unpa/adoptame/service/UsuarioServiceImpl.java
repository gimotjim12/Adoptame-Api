package mx.edu.unpa.adoptame.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import mx.edu.unpa.adoptame.model.Usuario;
import mx.edu.unpa.adoptame.repository.UsuarioRepository;
import mx.edu.unpa.adoptame.util.EmailValidator;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

	private final UsuarioRepository usuarioRepository;

	@Override
	public List<Usuario> obtenerTodos() {
		return usuarioRepository.findAll();
	}

	@Override
	public Optional<Usuario> obtenerPorId(Integer id) {
		return usuarioRepository.findById(id);
	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}

	@Override
	public Optional<Usuario> login(String email, String password) {
		String emailNormalizado = EmailValidator.normalize(email);
		return usuarioRepository.findByEmail(emailNormalizado)
			.filter(u -> u.getPassword() != null && u.getPassword().equals(password))
			.map(u -> {
				u.setPassword(null);
				return u;
			});
	}

	@Override
	public Usuario guardar(Usuario usuario) {
		usuario.setEmail(EmailValidator.normalize(usuario.getEmail()));
		if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
			usuario.setNombre("Pendiente");
		}
		if (usuario.getApellidoPaterno() == null || usuario.getApellidoPaterno().isBlank()) {
			usuario.setApellidoPaterno("-");
		}
		usuario.setIdUsuario(null);
		return usuarioRepository.save(usuario);
	}

	@Override
	public Optional<Usuario> actualizar(Integer id, Usuario datos) {
		return usuarioRepository.findById(id)
			.map(existente -> {
				existente.setNombre(datos.getNombre());
				existente.setApellidoPaterno(datos.getApellidoPaterno());
				existente.setApellidoMaterno(datos.getApellidoMaterno());
				existente.setEmail(EmailValidator.normalize(datos.getEmail()));
				if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
					existente.setPassword(datos.getPassword());
				}
				existente.setTelefono(datos.getTelefono());
				if (datos.getFotoPerfil() != null) {
					existente.setFotoPerfil(datos.getFotoPerfil());
				}
				if (datos.getActivo() != null) {
					existente.setActivo(datos.getActivo());
				}
				return usuarioRepository.save(existente);
			});
	}

	@Override
	public void eliminar(Integer id) {
		usuarioRepository.deleteById(id);
	}
}
