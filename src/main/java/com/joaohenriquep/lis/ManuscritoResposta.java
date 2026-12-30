package com.joaohenriquep.lis;

import java.time.LocalDateTime;

public record ManuscritoResposta(Long id, String titulo, String tituloExibido, String textoBruto,
        Modo modo, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {

    public static ManuscritoResposta de(Manuscrito m) {
        return new ManuscritoResposta(m.getId(), m.getTitulo(), m.getTituloExibido(), m.getTextoBruto(),
                m.getModo(), m.getDataCriacao(), m.getDataAtualizacao());
    }
}