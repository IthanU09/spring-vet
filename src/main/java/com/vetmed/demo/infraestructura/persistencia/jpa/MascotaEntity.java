package com.vetmed.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "mascotas")

public class MascotaEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idMascota;
	@Column(length = 80)
	private String nombre;
	@Column(length = 40)
	private String especie;
	@Column(length = 60)
	private String raza;
	@Column(length = 1)
	private String sexo;
	private LocalDate fechaNacimiento;
	private BigDecimal pesoKg;

}
