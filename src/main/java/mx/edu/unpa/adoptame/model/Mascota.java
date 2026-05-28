package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Mascota")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mascota {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idMascota")
	private Integer idMascota;

	@Column(name = "idUsuarioDonador", nullable = false)
	private Integer idUsuarioDonador;

	@Column(name = "idTipoMascota", nullable = false)
	private Integer idTipoMascota;

	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;

	@Column(name = "raza", length = 100)
	private String raza;

	@Enumerated(EnumType.STRING)
	@Column(name = "sexo", nullable = false)
	private Sexo sexo;

	@Column(name = "edadAproximada", length = 50)
	private String edadAproximada;

	@Column(name = "descripcion", columnDefinition = "TEXT")
	private String descripcion;

	@Enumerated(EnumType.STRING)
	@Column(name = "estadoAdopcion")
	private EstadoAdopcion estadoAdopcion = EstadoAdopcion.DISPONIBLE;

	@JdbcTypeCode(SqlTypes.TINYINT)
	@Column(name = "activo")
	private Boolean activo = true;

	@Column(name = "fechaPublicacion", insertable = false, updatable = false)
	private LocalDateTime fechaPublicacion;
}
