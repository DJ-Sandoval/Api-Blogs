package com.sandoval.Api_Blog.model.dao;

import com.sandoval.Api_Blog.model.entity.EntradaDiario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntradaDiarioDAO extends JpaRepository<EntradaDiario, Long> {
    // Buscar entradas cuyo título contenga el texto indicado.
    Page<EntradaDiario> findByTituloContainingIgnoreCase(
            String titulo,
            Pageable pageable
    );

    // Filtrar entradas por estado de ánimo.
    Page<EntradaDiario> findByEstadoAnimoIgnoreCase(
            String estadoAnimo,
            Pageable pageable
    );

    // Consultar únicamente las entradas favoritas.
    Page<EntradaDiario> findByFavoritaTrue(Pageable pageable);
}
