package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idUsuario")
	private Integer idUsuario;

	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;

	@Column(name = "apellidoPaterno", nullable = false, length = 100)
	private String apellidoPaterno;

	@Column(name = "apellidoMaterno", length = 100)
	private String apellidoMaterno;

	@Column(name = "email", nullable = false, unique = true, length = 150)
	private String email;

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@Column(name = "password", nullable = false, length = 255)
	private String password;

	@Column(name = "telefono", length = 20)
	private String telefono;

	@Column(name = "fotoPerfil", length = 255)
	private String fotoPerfil;

	@JdbcTypeCode(SqlTypes.TINYINT)
	@Column(name = "activo")
	private Boolean activo = true;

	@Column(name = "fechaRegistro", insertable = false, updatable = false)
	private LocalDateTime fechaRegistro;
}
