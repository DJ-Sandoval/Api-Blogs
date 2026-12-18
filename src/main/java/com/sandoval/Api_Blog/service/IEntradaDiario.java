package com.sandoval.Api_Blog.service;
import com.sandoval.Api_Blog.model.dto.request.EntradaDiarioRequest;
import com.sandoval.Api_Blog.model.dto.response.EntradaDiarioResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Defines the business operations available for managing journal entries.
 *
 * Provides methods to create, retrieve, update, delete, search,
 * and filter journal entries.
 *
 * All operations use DTOs to separate the API layer from
 * the persistence layer.
 *
 * @author DJ-Sandoval
 * @version 1.0
 */
public interface IEntradaDiario {

    // ==================== CREATE ====================

    /**
     * Creates a new journal entry using the provided information.
     *
     * @param request DTO containing the data required to create the entry.
     * @return the created journal entry as a response DTO.
     */
    EntradaDiarioResponse save(EntradaDiarioRequest request);


    // ==================== READ ====================

    /**
     * Retrieves a journal entry by its unique identifier.
     *
     * @param id unique identifier of the journal entry.
     * @return the requested journal entry, or null if it does not exist.
     */
    EntradaDiarioResponse findById(Long id);

    /**
     * Retrieves all journal entries using pagination and sorting.
     *
     * @param pageable pagination and sorting configuration.
     * @return a page containing the journal entries as response DTOs.
     */
    Page<EntradaDiarioResponse> findAll(Pageable pageable);


    // ==================== SEARCH AND FILTER ====================

    /**
     * Searches journal entries whose titles contain the specified text.
     * The search is case-insensitive and supports partial matches.
     *
     * @param titulo text used to search within journal entry titles.
     * @param pageable pagination and sorting configuration.
     * @return a page containing the matching journal entries.
     */
    Page<EntradaDiarioResponse> findByTitulo(
            String titulo,
            Pageable pageable
    );

    /**
     * Retrieves journal entries matching the specified mood.
     * The comparison is case-insensitive.
     *
     * @param estadoAnimo mood used to filter journal entries.
     * @param pageable pagination and sorting configuration.
     * @return a page containing journal entries with the specified mood.
     */
    Page<EntradaDiarioResponse> findByEstadoAnimo(
            String estadoAnimo,
            Pageable pageable
    );

    /**
     * Retrieves only journal entries marked as favorites.
     *
     * @param pageable pagination and sorting configuration.
     * @return a page containing the favorite journal entries.
     */
    Page<EntradaDiarioResponse> findFavoritas(Pageable pageable);


    // ==================== UPDATE ====================

    /**
     * Updates an existing journal entry with the provided information.
     *
     * @param id unique identifier of the journal entry to update.
     * @param request DTO containing the updated entry information.
     * @return the updated journal entry, or null if it does not exist.
     */
    EntradaDiarioResponse update(
            Long id,
            EntradaDiarioRequest request
    );


    // ==================== DELETE ====================

    /**
     * Deletes a journal entry using its unique identifier.
     *
     * @param id unique identifier of the journal entry to delete.
     */
    void deleteDiario(Long id);

}
