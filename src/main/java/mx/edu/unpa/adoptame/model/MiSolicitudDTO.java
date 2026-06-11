package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Solicitud vista desde el lado del solicitante, con datos de la mascota y del dueño. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MiSolicitudDTO {

	private Integer idSolicitud;
	private Integer idMascota;
	private String nombreMascota;
	private String descripcionTipo;
	private String urlImagenPrincipal;
	private EstadoAdopcion estadoAdopcion;
	private String mensaje;
	private EstadoSolicitud estadoSolicitud;
	private LocalDateTime fechaSolicitud;
	private SolicitanteDTO donador;
}
