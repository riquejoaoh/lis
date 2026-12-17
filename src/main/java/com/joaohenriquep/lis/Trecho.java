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
}