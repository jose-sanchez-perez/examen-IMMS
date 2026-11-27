package com.mx.app.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.app.Entity.Datos;

@Repository

public interface DatosRepository extends JpaRepository<Datos, Long>{

	Optional<Datos> findByNombre(String nombre);

}
