package com.apiprojeto.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "google")
public class Google {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "chaveUsuario")
	private String chaveUsuario;
	
	
	


	
	
	
	
	
	
	
	
	
	
	
	



	
	
	
	

}
