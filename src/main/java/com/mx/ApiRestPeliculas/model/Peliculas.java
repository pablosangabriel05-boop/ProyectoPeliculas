package com.mx.ApiRestPeliculas.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Mapear la tabla
/*CREATE TABLE PELICULAS(
ID_PELI NUMBER PRIMARY KEY,
NOMBRE VARCHAR2(70)NOT NULL,
PRECIO FLOAT NOT NULL,
FECHA_LANZ DATE,
STOCK INT NOT NULL
);*/

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="PELICULAS")
public class Peliculas{
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PELI", columnDefinition = "NUMBER", nullable = false)
	private Integer idPeli;
	
	@Column(name = "NOMBRE", columnDefinition = "Varchar(70)", nullable = false)
	private String nombre;
	
	@Column(name = "PRECIO", columnDefinition = "FLOAT", nullable = false)
	private Float precio;
	
	@Column(name = "FECHA_LANZ", columnDefinition = "DATE", nullable = true)
	private Date fechalanz;
	
	@Column(name = "STOCK", columnDefinition = "INT", nullable = false)
	private Integer stock;
	
	
}
