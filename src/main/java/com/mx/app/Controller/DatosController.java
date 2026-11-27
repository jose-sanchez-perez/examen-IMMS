package com.mx.app.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.app.DTO.DatosRequestDTO;
import com.mx.app.DTO.DatosResponceDTO;
import com.mx.app.Service.DatosService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("API/")
@RequiredArgsConstructor
public class DatosController {

	private final DatosService datosService;
	
	public DatosController (DatosService datosService) {
		this.datosService=datosService;
	}

	@GetMapping("lista")
	public ResponseEntity<List<DatosResponceDTO>> lista() {
		return ResponseEntity.ok(datosService.lista());
	}

	@GetMapping("buscar/{nombre}")
	public ResponseEntity<DatosResponceDTO> buscar(@PathVariable String nombre) {
		return ResponseEntity.ok(datosService.buscar(nombre));
	}

	@PostMapping("guardar")
	public ResponseEntity<DatosResponceDTO> guardar(@Valid @RequestBody DatosRequestDTO requestDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(datosService.guardar(requestDTO));
	}

	@PutMapping("editar/{id}")
	public ResponseEntity<DatosResponceDTO> editar(@PathVariable Long id, @Valid @RequestBody DatosRequestDTO requestDTO) {
		return ResponseEntity.ok(datosService.edtitar(id, requestDTO));
	}

	@DeleteMapping("eliminar/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		datosService.eliminar(id);
		return ResponseEntity.noContent().build();
	}

}
