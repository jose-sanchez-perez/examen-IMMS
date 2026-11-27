package com.mx.app.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class DatosResponceDTO {
	
	
	private Long id;
	
	private String nombre;
	
	private int edad;

	private String habilidades;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getHabilidades() {
		return habilidades;
	}

	public void setHabilidades(String habilidades) {
		this.habilidades = habilidades;
	}
	
	

}
