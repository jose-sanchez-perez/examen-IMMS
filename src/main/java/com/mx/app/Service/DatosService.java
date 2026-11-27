package com.mx.app.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.app.DTO.DatosRequestDTO;
import com.mx.app.DTO.DatosResponceDTO;
import com.mx.app.Entity.Datos;

@Service

public interface DatosService {
	
	DatosResponceDTO guardar (DatosRequestDTO requestDTO);
	
	DatosResponceDTO edtitar (Long id, DatosRequestDTO requestDTO);
	
	void eliminar (Long id);
	
	DatosResponceDTO buscar (String nombre);
	
	List<DatosResponceDTO>lista();

}
