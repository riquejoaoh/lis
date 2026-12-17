package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TrechoRepository extends JpaRepository<Trecho, Long> {

    List<Trecho> findByAssuntoIdOrderByOrdemAsc(Long assuntoId);

    List<Trecho> findByManuscritoIdAndAssuntoIsNull(Long manuscritoId);
}