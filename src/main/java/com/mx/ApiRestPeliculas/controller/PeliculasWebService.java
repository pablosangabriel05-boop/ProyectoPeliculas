package com.mx.ApiRestPeliculas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestPeliculas.dao.PeliculasDao;
import com.mx.ApiRestPeliculas.model.Peliculas;
import com.mx.ApiRestPeliculas.service.PeliculasSevImp;

@RestController
@RequestMapping(path = "PeliculasWebService")
@CrossOrigin
public class PeliculasWebService {
	
	@Autowired
	PeliculasSevImp peliSevImp;
	
	//http://localhost:9000/PeliculasWebService/mostrarRegistros
	@GetMapping(path = "mostrarRegistros")
	public List<Peliculas>mostrar(){
		return peliSevImp.mostrar();
	}
	
	//http://localhost:9000/PeliculasWebService/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Peliculas peliculas){
		try {
			boolean response = peliSevImp.guardar(peliculas);
			if(response == true)
				return new ResponseEntity<String>("Esa pelicula ya existe", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(peliculas,HttpStatus.CREATED);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar "+ e.getMessage(),HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/PeliculasWebService/buscarXid
	@PostMapping(path = "buscarXid")
	public  Peliculas buscar(@RequestBody Peliculas peliculas) {
		return peliSevImp.buscarXid(peliculas.getIdPeli());
	}
	
	//http://localhost:9000/PeliculasWebService/edita
	@PutMapping(path = "edita")
	public ResponseEntity<?>edita(@RequestBody Peliculas peliculas){
		
		try {
			boolean response = peliSevImp.edita(peliculas);
			
			if(response == false)
				return new ResponseEntity<String>("No existe ese idPelicula, no se puede editar", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(peliculas,HttpStatus.CREATED);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar "+ e.getMessage(), HttpStatus.OK);
		}
	}
	
	
	//http://localhost:9000/PeliculasWebService/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String>eliminar(@RequestBody Peliculas peliculas){
		try {
			boolean response = peliSevImp.eliminar(peliculas.getIdPeli());
			
			if(response == false)
				return new ResponseEntity<String>("No existe ese registro", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado correctamente", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar "+ e.getMessage(), HttpStatus.OK);
		}
	}
	
	
	//http://localhost:9000/PeliculasWebService/{BUSCAR_STOCK}
	//http://localhost:9000/PeliculasWebService/5
	@GetMapping(path = "{BUSCAR_STOCK}")
	public Peliculas buscarStock(@PathVariable("BUSCAR_STOCK")Integer BUSCAR_STOCK) {
		return peliSevImp.buscarXstock(BUSCAR_STOCK);
	}
	
	//http://localhost:9000/PeliculasWebService/eliminar/{nombre}
	//http://localhost:9000/PeliculasWebService/eliminar/Toystory
	@DeleteMapping(path = "eliminar/{nombre}")
	public void eliminarXnombre(@PathVariable("nombre")String nombre) {
		peliSevImp.eliminarXnombre(nombre);
		
	}
	
	//http://localhost:9000/PeliculasWebService/BUSCAR_FECHALANZ
	//http://localhost:9000/PeliculasWebService/2012-09-14
	@PostMapping(path = "{BUSCAR_FECHALANZ}")
	public Peliculas buscarXfechaLanz(@PathVariable("BUSCAR_FECHALANZ")Integer BUSCAR_FECHALANZ) {
		peliSevImp.buscarXfechaLanz(BUSCAR_FECHALANZ);
		return null;
	}


}
