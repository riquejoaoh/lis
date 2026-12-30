package com.joaohenriquep.lis;

import java.time.LocalDateTime;

public record ManuscritoResumo(Long id, String tituloExibido, Modo modo, LocalDateTime dataAtualizacao) {

    public static ManuscritoResumo de(Manuscrito m) {
        return new ManuscritoResumo(m.getId(), m.getTituloExibido(), m.getModo(), m.getDataAtualizacao());
    }
}