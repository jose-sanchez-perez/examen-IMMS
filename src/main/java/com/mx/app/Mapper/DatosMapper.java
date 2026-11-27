package com.mx.app.Mapper;

import com.mx.app.DTO.DatosRequestDTO;
import com.mx.app.DTO.DatosResponceDTO;
import com.mx.app.Entity.Datos;

public class DatosMapper {
	
//	private Long id;
//
//	private String nombre;
//
//	private int edad;
//
//	private String habilidades;
	
	public Datos toEntity(DatosRequestDTO requestDTO) {
		Datos dato = new Datos();
		
		dato.setId(requestDTO.getId());
		dato.setNombre(requestDTO.getNombre());
		dato.setEdad(requestDTO.getEdad());
		dato.setHabilidades(requestDTO.getHabilidades());
		
		return dato;
	}
	
	public DatosResponceDTO toResponceDTO(Datos dato) {
		DatosResponceDTO  responceDTO = new DatosResponceDTO();
		
		responceDTO.setId(dato.getId());
		responceDTO.setNombre(dato.getNombre());
		responceDTO.setEdad(dato.getEdad());
		responceDTO.setHabilidades(dato.getHabilidades());
		
		return responceDTO;
	}

}
