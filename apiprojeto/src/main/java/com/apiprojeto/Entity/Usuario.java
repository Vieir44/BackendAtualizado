package com.apiprojeto.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;






@Entity
@Table(name = "usuario")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "senha")
	private String senha;
	
	@Column(name = "nome")
	private String nome;
	
	@OneToOne
	@JoinColumn(name = "fk_google", nullable = false)
	private Google fk_google;

	public Usuario(Long id, String email, String senha, String nome) {
		super();
		this.id = id;
		this.email = email;
		this.senha = senha;
		this.nome = nome;
	}
	
	
	
	
	
	
	
	
	
	
	



	
	
	
	

}
