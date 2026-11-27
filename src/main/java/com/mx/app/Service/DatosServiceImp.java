package com.mx.app.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.app.DTO.DatosRequestDTO;
import com.mx.app.DTO.DatosResponceDTO;
import com.mx.app.Entity.Datos;
import com.mx.app.Mapper.DatosMapper;
import com.mx.app.Repository.DatosRepository;

@Service

public class DatosServiceImp implements DatosService {

	public final DatosMapper datosMapper;
	public final DatosRepository datosRepository;

	public DatosServiceImp(DatosMapper datosMapper, DatosRepository datosRepository) {
		this.datosMapper = datosMapper;
		this.datosRepository = datosRepository;
	}

	@Override
	public DatosResponceDTO guardar(DatosRequestDTO requestDTO) {
		// TODO Auto-generated method stub

		Datos dato = datosMapper.toEntity(requestDTO);
		Datos guardar = datosRepository.save(dato);

		return datosMapper.toResponceDTO(guardar);
	}

	@Override
	public DatosResponceDTO edtitar(Long id, DatosRequestDTO requestDTO) {
		// TODO Auto-generated method stub

		Datos dato = datosRepository.findById(id).orElseThrow(() -> new RuntimeException("Dato no encontrado" + id));

		dato.setId(requestDTO.getId());
		dato.setNombre(requestDTO.getNombre());
		dato.setEdad(requestDTO.getEdad());
		dato.setHabilidades(requestDTO.getHabilidades());

		Datos actualizar = datosRepository.save(dato);

		return datosMapper.toResponceDTO(actualizar);
	}

	@Override
	public void eliminar(Long id) {
		// TODO Auto-generated method stub

		if (!datosRepository.existsById(id)) {
			throw new RuntimeException("Dato no encontrado" + id);
		}
		datosRepository.deleteById(id);

	}

	@Override
	public DatosResponceDTO buscar(String nombre) {
		// TODO Auto-generated method stub

		Datos dato = datosRepository.findByNombre(nombre)
	            .orElseThrow(() -> new RuntimeException("dato no encontrado: " + nombre));

	    return datosMapper.toResponceDTO(dato);
	}

	@Override
	public List<DatosResponceDTO> lista() {
		// TODO Auto-generated method stub

		List<Datos> datos = datosRepository.findAll();
		List<DatosResponceDTO> respuesta = new ArrayList<>();

		for (Datos dato : datos) {
			respuesta.add(datosMapper.toResponceDTO(dato));
		}

		return respuesta;
	}

}
