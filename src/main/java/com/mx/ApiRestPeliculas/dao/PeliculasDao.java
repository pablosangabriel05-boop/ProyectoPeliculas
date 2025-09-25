package com.mx.ApiRestPeliculas.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestPeliculas.model.Peliculas;
import java.util.List;
import java.sql.Date;


public interface PeliculasDao extends JpaRepository<Peliculas, Integer> {
	
	public Peliculas findByStock(Integer stock);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM PELICULAS WHERE NOMBRE=NOMBRE", nativeQuery = true)
	public void eliminarXnombre(@Param("NOMBRE")String nombre);
	

}
