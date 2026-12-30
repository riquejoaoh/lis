package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AssuntoRepository extends JpaRepository<Assunto, Long> {

    List<Assunto> findByManuscritoIdOrderByOrdemAsc(Long manuscritoId);

    void deleteByManuscritoId(Long manuscritoId);
}