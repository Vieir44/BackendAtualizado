package com.apiprojeto.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;






@Entity
@Table(name = "leitura")
public class Leitura {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "fksensores", nullable = false)
	private Sensores fksensores;
	
	@Column(name = "valor")
	private double valor;
	
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}
	


	public Leitura(Long id, Sensores fksensores, double valor, String timestamp) {
		super();
		this.id = id;
		this.fksensores = fksensores;
		this.valor = valor;
		
	}
	
	
	
	
	
	
	
	
	
	
	



	
	
	
	

}
