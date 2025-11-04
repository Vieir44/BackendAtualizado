package com.apiprojeto.Entity;

import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "plantacao")
public class Plantacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    
    @Column(name = "nome")
    private String nome;
    
    @Column(name = "dataCriacao")
    private LocalDateTime dataCriacao;
    
    

    @ManyToMany(mappedBy = "plantacoes")
    private Set<Pessoa> pessoas;
    
    @ManyToMany(mappedBy = "plantacoes")
    private Set<Sensores> sensores;
    
    @ManyToOne
	@JoinColumn(name = "id_endereco",nullable = false)
	private Endereco endereco;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Pessoa> getPessoas() {
        return pessoas;
    }

    public void setPessoas(Set<Pessoa> pessoas) {
        this.pessoas = pessoas;
    }

	public Plantacao(Long id, String nome, Set<Pessoa> pessoas, Set<Sensores> sensores, Endereco endereco) {
		super();
		this.id = id;
		this.nome = nome;
		this.pessoas = pessoas;
		this.sensores = sensores;
		this.endereco = endereco;
	}
    
    
}
