package br.edu.ifpb.deb.DWEB.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private int codigo;

    private String professor;
    private int capacidade;

    public Disciplina() {}

    public Disciplina(String nome, int codigo, String professor, int capacidade) {
        this.nome = nome;
        this.codigo = codigo;
        this.professor = professor;
        this.capacidade = capacidade;
    }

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

    public int getCodigo() { 
        return codigo; }

    public void setCodigo(int codigo) { 
        this.codigo = codigo; 
    }

    public String getProfessor() { 
        return professor; 
    }

    public void setProfessor(String professor) { 
        this.professor = professor; }

    public int getCapacidade() { 
        return capacidade; 
    }

    public void setCapacidade(int capacidade) { 
        this.capacidade = capacidade; 
    }
}