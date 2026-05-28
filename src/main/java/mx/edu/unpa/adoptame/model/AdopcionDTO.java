package mx.edu.unpa.adoptame.model;

import lombok.Data;

@Data
public class AdopcionDTO {

	private Integer idSolicitud;
	private Integer idMascota;
	private Integer idUsuarioAdoptante;
	private String observaciones;
}
