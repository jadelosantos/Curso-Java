package com.carreful.web.model;


import jakarta.persistence.*;

@Entity
@Table(name = "empleados")
public class Empleado {
	
	//ES UNA REPRESENTACION FIEL DE LA TABLA DE LA BBDD
	//LOS ATRIBUTOS SON LOS CAMPOS DE LA TABLA 
	//ESTO SIRVE PARA CREAR LA ESTRUCTURA DE LA TABLA DE LA BBDD
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nombre;
	private String email;
	private String departamento;
	
	//CONSTRUCTOR VACIO
	public Empleado() {}
	
	//SETTER Y GEETERS DE TODOS LOS ATRIBUTOS 
	//GETTER
	public Integer getId() {
		
		return id;
	}
	
	
	public String getNombre() {
		
		return nombre;
	}
	
	
	public String getEmail() {
		
		return email;
	}
	
	
	public String getDepartamento() {
		
		return departamento;
	}
	
	
	//SETTERS
	public void setId(Integer id) {
		
		this.id = id;
	}
	
	
	public void setNombre(String nombre) {
		
		this.nombre = nombre;
	}
	
	
	public void setEmail(String email) {
		
		this.email = email;
	}
	
	
	
	public void setDepartamento(String departamento) {
		
		this.departamento = departamento;
	}


}
