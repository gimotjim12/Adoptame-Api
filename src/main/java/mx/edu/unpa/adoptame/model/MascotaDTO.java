package mx.edu.unpa.adoptame.model;

import lombok.Data;

@Data
public class MascotaDTO {

	private Integer idUsuarioDonador;
	private Integer idTipoMascota;
	private String nombre;
	private String raza;
	private Sexo sexo;
	private String edadAproximada;
	private String descripcion;
	private EstadoAdopcion estadoAdopcion;
	private Boolean activo;
}
