package com.vetmed.demo.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "veterinarios")

public class VeterinarioEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idVeterinario;
	@Column(length = 15, unique = true)
	private String cedula;
	@Column(length = 120)
	private String nombreCompleto;
	@Column(length = 80)
	private String especialidad;
	@Column(length = 20)
	private String telefono;
	@Column(length = 120, unique = true)
	private String email;
	private boolean activo;

}