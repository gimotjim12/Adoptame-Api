package mx.edu.unpa.adoptame.model;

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
@Table(name = "CatTipoMascota")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CatTipoMascota {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idTipoMascota")
	private Integer idTipoMascota;

	@Column(name = "descripcion", nullable = false, length = 50)
	private String descripcion;

	@JdbcTypeCode(SqlTypes.TINYINT)
	@Column(name = "activo")
	private Boolean activo = true;
}
