package com.apiprojeto.Entity;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;






@Entity
@Table(name = "tipoinformacao")
public class TipoInformacao {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToMany(mappedBy = "tipoinformacoes")
    private Set<Sensores> sensores;
	
	@Column(name = "descricao")
	private String descricao;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Set<Sensores> getSensores() {
		return sensores;
	}

	public void setSensores(Set<Sensores> sensores) {
		this.sensores = sensores;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public TipoInformacao(Long id, Set<Sensores> sensores, String descricao) {
		super();
		this.id = id;
		this.sensores = sensores;
		this.descricao = descricao;
	}

	
	
	
	
	
	
	
	
	
	
	
	



	
	
	
	

}
