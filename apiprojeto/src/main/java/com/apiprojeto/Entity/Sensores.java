package com.apiprojeto.Entity;


import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;






@Entity
@Table(name = "sensores")
public class Sensores {
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<Plantacao> getPlantacoes() {
		return plantacoes;
	}

	public void setPlantacoes(List<Plantacao> plantacoes) {
		this.plantacoes = plantacoes;
	}

	public List<TipoInformacao> getTipoinformacoes() {
		return tipoinformacoes;
	}

	public void setTipoinformacao(List<TipoInformacao> tipoinformacoes) {
		this.tipoinformacoes = tipoinformacoes;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public boolean Publicopriv() {
		return publicopriv;
	}

	public void setPublicopriv(boolean publicopriv) {
		this.publicopriv = publicopriv;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "plantacao_sensores",
        joinColumns = @JoinColumn(name = "id_sensores", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "plantacao_id", referencedColumnName = "id")
    )
    private List<Plantacao> plantacoes;
	
	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "sensores_tipoinformacoes",
        joinColumns = @JoinColumn(name = "id_sensores", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "id_tipoInformacoes", referencedColumnName = "id")
    )
    private List<TipoInformacao> tipoinformacoes;
	
	@Column(name = "link")
	private String link;
	
	@Column(name = "publicopriv")
	private boolean publicopriv;

	public Sensores(Long id, List<Plantacao> plantacoes, List<TipoInformacao> tipoinformacoes, String link,
			boolean publicopriv) {
		super();
		this.id = id;
		this.plantacoes = plantacoes;
		this.tipoinformacoes = tipoinformacoes;
		this.link = link;
		this.publicopriv = publicopriv;
	}
	
	
	
	
	
	
	
	
	
	
	
	



	
	
	
	

}
