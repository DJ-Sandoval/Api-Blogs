package com.sandoval.Api_Blog.service.impl;
import com.sandoval.Api_Blog.model.dao.EntradaDiarioDAO;
import com.sandoval.Api_Blog.model.dto.request.EntradaDiarioRequest;
import com.sandoval.Api_Blog.model.dto.response.EntradaDiarioResponse;
import com.sandoval.Api_Blog.model.entity.EntradaDiario;
import com.sandoval.Api_Blog.service.IEntradaDiario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntradaDiarioImpl implements IEntradaDiario {

    @Autowired
    private EntradaDiarioDAO entradaDiarioDAO;

    @Transactional
    @Override
    public EntradaDiarioResponse save(EntradaDiarioRequest request) {

        EntradaDiario entradaDiario = EntradaDiario.builder()
                .titulo(request.getTitulo())
                .contenido(request.getContenido())
                .estadoAnimo(request.getEstadoAnimo())
                .favorita(request.isFavorita())
                .build();

        EntradaDiario entradaGuardada = entradaDiarioDAO.save(entradaDiario);

        return convertToResponse(entradaGuardada);
    }

    @Transactional(readOnly = true)
    @Override
    public EntradaDiarioResponse findById(Long id) {

        EntradaDiario entradaDiario = entradaDiarioDAO.findById(id)
                .orElse(null);

        if (entradaDiario == null) {
            return null;
        }

        return convertToResponse(entradaDiario);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<EntradaDiarioResponse> findAll(Pageable pageable) {
        return entradaDiarioDAO.findAll(pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<EntradaDiarioResponse> findByTitulo(
            String titulo,
            Pageable pageable) {

        return entradaDiarioDAO
                .findByTituloContainingIgnoreCase(titulo, pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<EntradaDiarioResponse> findByEstadoAnimo(
            String estadoAnimo,
            Pageable pageable) {

        return entradaDiarioDAO
                .findByEstadoAnimoIgnoreCase(estadoAnimo, pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<EntradaDiarioResponse> findFavoritas(Pageable pageable) {

        return entradaDiarioDAO
                .findByFavoritaTrue(pageable)
                .map(this::convertToResponse);
    }

    @Transactional
    @Override
    public EntradaDiarioResponse update(
            Long id,
            EntradaDiarioRequest request) {

        // 1. Buscar la entrada existente
        EntradaDiario entradaExistente = entradaDiarioDAO.findById(id)
                .orElse(null);

        // 2. Comprobar que exista
        if (entradaExistente == null) {
            return null;
        }

        // 3. Actualizar los atributos
        entradaExistente.setTitulo(request.getTitulo());
        entradaExistente.setContenido(request.getContenido());
        entradaExistente.setEstadoAnimo(request.getEstadoAnimo());
        entradaExistente.setFavorita(request.isFavorita());

        // 4. Guardar la entidad existente
        EntradaDiario entradaActualizada =
                entradaDiarioDAO.save(entradaExistente);

        return convertToResponse(entradaActualizada);
    }

    @Transactional
    @Override
    public void deleteDiario(Long id) {

        entradaDiarioDAO.deleteById(id);
    }

    // Conversión de Entity a Response
    private EntradaDiarioResponse convertToResponse(
            EntradaDiario entradaDiario) {

        return EntradaDiarioResponse.builder()
                .id(entradaDiario.getId())
                .titulo(entradaDiario.getTitulo())
                .contenido(entradaDiario.getContenido())
                .estadoAnimo(entradaDiario.getEstadoAnimo())
                .favorita(entradaDiario.isFavorita())
                .fechaCreacion(entradaDiario.getFechaCreacion())
                .fechaActualizacion(entradaDiario.getFechaActualizacion())
                .build();
    }
}
