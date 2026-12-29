package com.joaohenriquep.lis;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TextoOrganizadoService {

    private final ManuscritoService manuscritoService;
    private final AssuntoRepository assuntoRepo;
    private final TrechoRepository trechoRepo;

    public TextoOrganizadoService(ManuscritoService manuscritoService,
            AssuntoRepository assuntoRepo,
            TrechoRepository trechoRepo) {
        this.manuscritoService = manuscritoService;
        this.assuntoRepo = assuntoRepo;
        this.trechoRepo = trechoRepo;
    }

    public TextoOrganizado montar(Long manuscritoId) {
        Manuscrito m = manuscritoService.buscar(manuscritoId);
        List<SecaoOrganizada> secoes = new ArrayList<>();

        for (Assunto a : assuntoRepo.findByManuscritoIdOrderByOrdemAsc(manuscritoId)) {
            List<TrechoResposta> trechos = trechoRepo.findByAssuntoIdOrderByOrdemAsc(a.getId())
                    .stream().map(TrechoResposta::de).toList();
            secoes.add(new SecaoOrganizada(a.getNome(), trechos));
        }

        List<Trecho> orfaos = trechoRepo.findByManuscritoIdAndAssuntoIsNullOrderByIdAsc(manuscritoId);
        if (!orfaos.isEmpty()) {
            secoes.add(new SecaoOrganizada("Sem assunto",
                    orfaos.stream().map(TrechoResposta::de).toList()));
        }

        return new TextoOrganizado(m.getTituloExibido(), secoes);
    }
}