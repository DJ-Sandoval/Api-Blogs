package com.sandoval.Api_Blog.service;

import com.sandoval.Api_Blog.model.entity.EntradaDiario;

public interface IEntradaDiario {
    /**
     * Saves a new journal entry or updates an existing one.
     *
     * @param entradaDiario the journal entry entity to be persisted.
     * @return the persisted journal entry.
     */
    EntradaDiario save(EntradaDiario entradaDiario);

    /**
     * Retrieves a journal entry by its unique identifier.
     *
     * @param id the unique identifier of the journal entry.
     * @return the journal entry associated with the specified ID.
     */
    EntradaDiario findById(Long id);

    /**
     * Deletes the specified journal entry from the persistence storage.
     *
     * @param entradaDiario the journal entry entity to be deleted.
     */
    void deleteDiario(EntradaDiario entradaDiario);
}
