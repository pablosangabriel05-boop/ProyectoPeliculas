package com.mx.ApiRestPeliculas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestPeliculas.dao.PeliculasDao;
import com.mx.ApiRestPeliculas.model.Peliculas;


@Service
public class PeliculasSevImp {
	
	@Autowired
	PeliculasDao peliDao;
	
	@Transactional(readOnly = true)
	public List<Peliculas>mostrar(){
		List<Peliculas>listaNueva=peliDao.findAll();
		
		return listaNueva;
	}
	
	@Transactional
	public boolean guardar(Peliculas peliculas) {
		boolean bandera = false;
		
		for(Peliculas e : mostrar()) {
			if(e.getNombre().equals(peliculas.getNombre())) {
				break;
			}
		}
		if(bandera == false)
			peliDao.save(peliculas);
		
		return bandera;
	}
	
	@Transactional(readOnly = true)
	public Peliculas buscarXid(Integer idPelicula) {
		Peliculas peliculaEncontrar = peliDao.findById(idPelicula).orElse(null);
		return peliculaEncontrar;
	}
	
	
	
	@Transactional
	public boolean edita(Peliculas peliculas) {
		Peliculas peliculaEnco=buscarXid(peliculas.getIdPeli());
		
		if(peliculaEnco!=null) {
			peliDao.save(peliculas);
			return true;
		}else
			return false;
	}
	
	@Transactional
	public boolean eliminar(Integer idPelicula) {
		Peliculas peliculaEncontrar=buscarXid(idPelicula);
		if(peliculaEncontrar !=null) {
			peliDao.deleteById(idPelicula);
			return true;
		}else 
			return false;
	}
	
	@Transactional(readOnly = true)
	public Peliculas buscarXstock(Integer buscarStock) {
		return peliDao.findByStock(buscarStock);
	}
	
	public void eliminarXnombre(String nombre) {
		peliDao.eliminarXnombre(nombre);
	}
	
	@Transactional(readOnly = true)
	public Optional<Peliculas> buscarXfechaLanz(Integer fechaLanz) {
		return peliDao.findById(fechaLanz);
		
	}

}
