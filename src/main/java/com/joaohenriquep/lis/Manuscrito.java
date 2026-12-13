package com.joaohenriquep.lis;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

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

    protected Manuscrito() { }

    public Manuscrito(String titulo, String textoBruto) {
        this.titulo = titulo;
        this.textoBruto = textoBruto;
    }

    
    
    
}
