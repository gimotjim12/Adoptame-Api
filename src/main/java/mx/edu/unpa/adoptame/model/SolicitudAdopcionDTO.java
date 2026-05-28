package mx.edu.unpa.adoptame.model;

import lombok.Data;

@Data
public class SolicitudAdopcionDTO {

	private Integer idMascota;
	private Integer idUsuarioSolicitante;
	private String mensaje;
	private EstadoSolicitud estadoSolicitud;
}
