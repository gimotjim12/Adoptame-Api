package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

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
@Table(name = "ImagenMascota")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenMascota {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idImagen")
	private Integer idImagen;

	@Column(name = "idMascota", nullable = false)
	private Integer idMascota;

	@Column(name = "urlImagen", nullable = false, length = 255)
	private String urlImagen;

	@JdbcTypeCode(SqlTypes.TINYINT)
	@Column(name = "imagenPrincipal")
	private Boolean imagenPrincipal = false;

	@Column(name = "fechaSubida", insertable = false, updatable = false)
	private LocalDateTime fechaSubida;
}
