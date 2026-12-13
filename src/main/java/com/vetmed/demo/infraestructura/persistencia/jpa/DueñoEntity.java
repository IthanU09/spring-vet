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
@Table(name = "dueños")

public class DueñoEntity implements Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idDueno;
	@Column(length = 15, unique = true)
	private String cedula;
	@Column(length = 120)
	private String nombreCompleto;
	@Column(length = 20)
	private String telefono;
	@Column(length = 120)
	private String email;
	@Column(length = 200)
	private String direccion;

}
