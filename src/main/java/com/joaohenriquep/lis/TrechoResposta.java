package com.joaohenriquep.lis;

public record TrechoResposta(Long id, String texto, int ordem, Integer inicioNoBruto,
                             Integer fimNoBruto, boolean editado) {

    public static TrechoResposta de(Trecho t) {
        return new TrechoResposta(t.getId(), t.getTexto(), t.getOrdem(),
                t.getInicioNoBruto(), t.getFimNoBruto(), t.isEditado());
    }
}