package com.joaohenriquep.lis;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Assunto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    private int ordem;

    @ManyToOne(optional = false)
    @JoinColumn(name = "manuscrito_id", nullable = false)
    private Manuscrito manuscrito;

    protected Assunto() {
    }

    public Assunto(Manuscrito manuscrito, String nome, int ordem) {
        this.manuscrito = manuscrito;
        this.nome = nome;
        this.ordem = ordem;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getOrdem() {
        return ordem;
    }

    public Manuscrito getManuscrito() {
        return manuscrito;
    }

    public void renomear(String novoNome) {
        this.nome = novoNome;
    }

    public void mudarOrdem(int novaOrdem) {
        this.ordem = novaOrdem;
    }

}