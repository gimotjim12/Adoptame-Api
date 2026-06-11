package mx.edu.unpa.adoptame.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MascotaPublicadaDTO {

	private Integer idMascota;
	private Integer idUsuarioDonador;
	private Integer idTipoMascota;
	private String descripcionTipo;
	private String nombre;
	private String raza;
	private Sexo sexo;
	private String edadAproximada;
	private String descripcion;
	private EstadoAdopcion estadoAdopcion;
	private Boolean activo;
	private LocalDateTime fechaPublicacion;
	private String urlImagenPrincipal;
	private Integer totalSolicitudes;
	private List<SolicitudDetalleDTO> solicitudes = new ArrayList<>();
}
