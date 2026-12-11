package com.sandoval.Api_Blog.service.impl;

import com.sandoval.Api_Blog.model.dao.EntradaDiarioDAO;
import com.sandoval.Api_Blog.model.entity.EntradaDiario;
import com.sandoval.Api_Blog.service.IEntradaDiario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntradaDiarioImpl implements IEntradaDiario {
    @Autowired
    private EntradaDiarioDAO entradaDiarioDAO;

    @Transactional
    @Override
    public EntradaDiario save(EntradaDiario entradaDiario) {
        return entradaDiarioDAO.save(entradaDiario);
    }

    @Transactional(readOnly = true)
    @Override
    public EntradaDiario findById(Long id) {
        return entradaDiarioDAO.findById(id).orElse(null);
    }

    @Transactional
    @Override
    public void deleteDiario(EntradaDiario entradaDiario) {
        entradaDiarioDAO.delete(entradaDiario);
    }
}
