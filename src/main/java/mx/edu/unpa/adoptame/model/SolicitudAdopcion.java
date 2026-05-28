package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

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
@Table(name = "SolicitudAdopcion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudAdopcion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idSolicitud")
	private Integer idSolicitud;

	@Column(name = "idMascota", nullable = false)
	private Integer idMascota;

	@Column(name = "idUsuarioSolicitante", nullable = false)
	private Integer idUsuarioSolicitante;

	@Column(name = "mensaje", columnDefinition = "TEXT")
	private String mensaje;

	@Enumerated(EnumType.STRING)
	@Column(name = "estadoSolicitud")
	private EstadoSolicitud estadoSolicitud = EstadoSolicitud.PENDIENTE;

	@Column(name = "fechaSolicitud", insertable = false, updatable = false)
	private LocalDateTime fechaSolicitud;
}
