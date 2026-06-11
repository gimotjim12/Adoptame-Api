package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudDetalleDTO {

	private Integer idSolicitud;
	private Integer idMascota;
	private String mensaje;
	private EstadoSolicitud estadoSolicitud;
	private LocalDateTime fechaSolicitud;
	private SolicitanteDTO solicitante;
}
