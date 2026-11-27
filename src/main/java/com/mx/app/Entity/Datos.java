package com.mx.app.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@Entity
@Table(name = "DATOS")
@AllArgsConstructor
@NoArgsConstructor

public class Datos {

//	CREATE TABLE DATOS (
//			ID NUMBER PRIMARY KEY,
//			NOMBRE NVARCHAR2(50) NOT NULL,
////			EDAD NUMBER(3),
////			HABILIDADES NVARCHAR2(50) NOT NULL
//			);

	@Id
	@Column(name = "ID", columnDefinition = "NUMBER", nullable = false)
	private Long id;
	@Column(name = "NOMBRE", columnDefinition = "NVARCHAR2(50)", nullable = false)
	private String nombre;
	@Column(name = "EDAD", columnDefinition = "NUMBER(3)", nullable = false)
	private int edad;
	@Column(name = "HABILIDADES", columnDefinition = "NVARCHAR2(50)", nullable = false)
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
