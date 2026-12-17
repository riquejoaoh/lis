package com.joaohenriquep.lis;

public record AssuntoResposta(Long id, String nome, int ordem) {

    public static AssuntoResposta de(Assunto assunto) {
        return new AssuntoResposta(assunto.getId(), assunto.getNome(), assunto.getOrdem());
    }
}