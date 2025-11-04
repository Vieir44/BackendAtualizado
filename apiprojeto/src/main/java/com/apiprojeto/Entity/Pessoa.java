package com.apiprojeto.Entity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;





@Entity
@Table(name = "pessoa")
public class Pessoa {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@OneToOne
	@JoinColumn(name = "fk_usuario", nullable = false)
	private Usuario fk_usuario;
	
	
	@NotBlank
	private String proprietario;

	@NotBlank
	private String termos;
	
	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "pessoa_plantacao",
        joinColumns = @JoinColumn(name = "pessoa_id", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "plantacao_id", referencedColumnName = "id")
    )
    private Set<Plantacao> plantacoes;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProprietario() {
		return proprietario;
	}

	public void setProprietario(String proprietario) {
		this.proprietario = proprietario;
	}

	public String getTermos() {
		return termos;
	}

	public void setTermos(String termos) {
		this.termos = termos;
	}

	public Pessoa(Long id, Usuario fk_usuario, @NotBlank String proprietario, @NotBlank String termos,
			Set<Plantacao> plantacoes) {
		super();
		this.id = id;
		this.fk_usuario = fk_usuario;
		this.proprietario = proprietario;
		this.termos = termos;
		this.plantacoes = plantacoes;
	}

	
	

	

	
	
	
	

}
