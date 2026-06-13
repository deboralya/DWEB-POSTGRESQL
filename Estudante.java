package br.edu.ifpb.deb.DWEB.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Estudante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private int matricula;

    private String endereco;
    private String telefone;

    public Estudante() {}

    public Estudante(String nome, int matricula, String endereco, String telefone) {
        this.nome = nome;
        this.matricula = matricula;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public Long getId() { 
        return id; }

    public void setId(Long id) { 
        this.id = id; }

    public String getNome() { 
        return nome; }

    public void setNome(String nome) { 
        this.nome = nome; }

    public int getMatricula() { 
        return matricula; }

    public void setMatricula(int matricula) { 
        this.matricula = matricula; }

    public String getEndereco() { 
        return endereco; }

    public void setEndereco(String endereco) { 
        this.endereco = endereco; }

    public String getTelefone() { 
        return telefone; }

    public void setTelefone(String telefone) { 
        this.telefone = telefone; }
}