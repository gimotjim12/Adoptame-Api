package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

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
@Table(name = "Adopcion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Adopcion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idAdopcion")
	private Integer idAdopcion;

	@Column(name = "idSolicitud", nullable = false)
	private Integer idSolicitud;

	@Column(name = "idMascota", nullable = false)
	private Integer idMascota;

	@Column(name = "idUsuarioAdoptante", nullable = false)
	private Integer idUsuarioAdoptante;

	@Column(name = "fechaAdopcion", insertable = false, updatable = false)
	private LocalDateTime fechaAdopcion;

	@Column(name = "observaciones", columnDefinition = "TEXT")
	private String observaciones;
}
