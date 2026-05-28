package mx.edu.unpa.adoptame.model;

import lombok.Data;

@Data
public class ImagenMascotaDTO {

	private Integer idMascota;
	private String urlImagen;
	private Boolean imagenPrincipal;
}
