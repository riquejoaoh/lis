package com.joaohenriquep.lis;

import java.time.LocalDateTime;
import java.util.Arrays;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Manuscrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String textoBruto;

    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    @Enumerated(EnumType.STRING)
    private Modo modo = Modo.RASCUNHO;

    protected Manuscrito() {
    }

    public Manuscrito(String titulo, String textoBruto) {
        this.titulo = titulo;
        this.textoBruto = textoBruto;
    }

    public Long getId() {
        return this.id;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getTextoBruto() {
        return this.textoBruto;
    }

    public LocalDateTime getDataCriacao() {
        return this.dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return this.dataAtualizacao;
    }

    public Modo getModo() {
        return this.modo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setTextoBruto(String textoBruto) {
        if (modo == Modo.ORGANIZACAO) {
            throw new IllegalStateException("No modo organizacao, o bruto so aceita acrescimos no final");
        } else {
            this.textoBruto = textoBruto;
        }
    }

    public void acrescentarAoBruto(String acrescimo) {
        if (this.textoBruto == null) {
            this.textoBruto = acrescimo;
        } else {
            this.textoBruto = this.textoBruto + acrescimo;
        }
    }

    public void entrarEmOrganizacao() {
        this.modo = Modo.ORGANIZACAO;
    }

    public void voltarAoRascunho() {
        this.modo = Modo.RASCUNHO;
    }

    @PrePersist
    void aoCriar() {
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = this.dataCriacao;
    }

    @PreUpdate
    void aoAtualizar() {
        this.dataAtualizacao = LocalDateTime.now();
    }

    private String incipit(int quantidade) {
        String[] palavras = textoBruto.trim().split("\\s+");
        int limite = Math.min(quantidade, palavras.length);
        return String.join(" ", Arrays.copyOfRange(palavras, 0, limite));
    }

    public String getTituloExibido() {
        if (titulo != null && !titulo.isBlank()) {
            return titulo;
        }
        if (textoBruto == null || textoBruto.isBlank()) {
            return "(sem titulo)";
        }
        return incipit(3);
    }

}
