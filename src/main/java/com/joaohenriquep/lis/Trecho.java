package com.joaohenriquep.lis;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Trecho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String texto;

    @Column(columnDefinition = "TEXT")
    private String textoOriginal;

    private int ordem;

    private Integer inicioNoBruto;

    private Integer fimNoBruto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "manuscrito_id", nullable = false)
    private Manuscrito manuscrito;

    @ManyToOne
    @JoinColumn(name = "assunto_id")
    private Assunto assunto;

    protected Trecho() {
    }

    public Trecho(Manuscrito manuscrito, Assunto assunto, String texto,
            int ordem, int inicioNoBruto, int fimNoBruto) {
        this.manuscrito = manuscrito;
        this.assunto = assunto;
        this.texto = texto;
        this.textoOriginal = texto;
        this.ordem = ordem;
        this.inicioNoBruto = inicioNoBruto;
        this.fimNoBruto = fimNoBruto;
    }

    public Trecho(Manuscrito manuscrito, Assunto assunto, String texto, int ordem) {
        this.manuscrito = manuscrito;
        this.assunto = assunto;
        this.texto = texto;
        this.ordem = ordem;
    }

    public Long getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public String getTextoOriginal() {
        return textoOriginal;
    }

    public int getOrdem() {
        return ordem;
    }

    public Integer getInicioNoBruto() {
        return inicioNoBruto;
    }

    public Integer getFimNoBruto() {
        return fimNoBruto;
    }

    public Manuscrito getManuscrito() {
        return manuscrito;
    }

    public Assunto getAssunto() {
        return assunto;
    }

    public void moverPara(Assunto novoAssunto, int novaOrdem) {
        this.assunto = novoAssunto;
        this.ordem = novaOrdem;
    }

    public void descerUmaPosicao() {
        this.ordem = this.ordem + 1;
    }

    public Trecho dividirEm(int posicao) {
        String primeira = texto.substring(0, posicao);
        String segunda = texto.substring(posicao);
        boolean intacto = inicioNoBruto != null && texto.equals(textoOriginal);

        Trecho novo;
        if (intacto) {
            int corte = inicioNoBruto + posicao;
            novo = new Trecho(manuscrito, assunto, segunda, ordem + 1, corte, fimNoBruto);
            this.fimNoBruto = corte;
            this.textoOriginal = primeira;
        } else {
            novo = new Trecho(manuscrito, assunto, segunda, ordem + 1);
            this.inicioNoBruto = null;
            this.fimNoBruto = null;
            this.textoOriginal = null;
        }
        this.texto = primeira;
        return novo;
    }

    public void ficarSemAssunto() {
        this.assunto = null;
    }

    public void editarTexto(String novoTexto) {
        this.texto = novoTexto;
    }

    public void restaurarOriginal() {
        this.texto = this.textoOriginal;
    }

    public boolean isEditado() {
        return textoOriginal != null && !texto.equals(textoOriginal);
    }

    public void mudarOrdem(int novaOrdem) {
        this.ordem = novaOrdem;
    }

    public void reposicionar(Integer inicio, Integer fim) {
        this.inicioNoBruto = inicio;
        this.fimNoBruto = fim;
    }
}