package com.sandoval.Api_Blog.controller;
import com.sandoval.Api_Blog.model.dto.request.EntradaDiarioRequest;
import com.sandoval.Api_Blog.model.dto.response.EntradaDiarioResponse;
import com.sandoval.Api_Blog.service.IEntradaDiario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/v1")
public class EntradaDiarioController {

    @Autowired
    private IEntradaDiario iEntradaService;

    @PostMapping("/blog/create")
    public ResponseEntity<EntradaDiarioResponse> createBlog(
            @Valid @RequestBody EntradaDiarioRequest request) {

        EntradaDiarioResponse response = iEntradaService.save(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/blog/update/{id}")
    public ResponseEntity<EntradaDiarioResponse> updateBlog(
            @PathVariable Long id,
            @Valid @RequestBody EntradaDiarioRequest request) {

        EntradaDiarioResponse response =
                iEntradaService.update(id, request);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/blog/{id}")
    public ResponseEntity<EntradaDiarioResponse> showById(
            @PathVariable Long id) {

        EntradaDiarioResponse response = iEntradaService.findById(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/blog")
    public ResponseEntity<Page<EntradaDiarioResponse>> findAll(
            @PageableDefault(
                    size = 10,
                    sort = "fechaCreacion",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        int pageSize = Math.max(1, Math.min(pageable.getPageSize(), 100));

        Pageable pageRequest = PageRequest.of(
                pageable.getPageNumber(),
                pageSize,
                pageable.getSort()
        );

        Page<EntradaDiarioResponse> response =
                iEntradaService.findAll(pageRequest);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/blog/buscar")
    public ResponseEntity<Page<EntradaDiarioResponse>> findByTitulo(
            @RequestParam String titulo,
            @PageableDefault(
                    size = 10,
                    sort = "fechaCreacion",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        if (titulo.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Pageable pageRequest = normalizePageable(pageable);

        return ResponseEntity.ok(
                iEntradaService.findByTitulo(titulo.trim(), pageRequest)
        );
    }

    @GetMapping("/blog/estado-animo")
    public ResponseEntity<Page<EntradaDiarioResponse>> findByEstadoAnimo(
            @RequestParam String estadoAnimo,
            @PageableDefault(
                    size = 10,
                    sort = "fechaCreacion",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        if (estadoAnimo.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Pageable pageRequest = normalizePageable(pageable);

        return ResponseEntity.ok(
                iEntradaService.findByEstadoAnimo(
                        estadoAnimo.trim(),
                        pageRequest
                )
        );
    }

    @GetMapping("/blog/favoritas")
    public ResponseEntity<Page<EntradaDiarioResponse>> findFavoritas(
            @PageableDefault(
                    size = 10,
                    sort = "fechaCreacion",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        Pageable pageRequest = normalizePageable(pageable);

        return ResponseEntity.ok(
                iEntradaService.findFavoritas(pageRequest)
        );
    }

    @DeleteMapping("/blog/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        EntradaDiarioResponse response = iEntradaService.findById(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        iEntradaService.deleteDiario(id);

        return ResponseEntity.noContent().build();
    }

    private Pageable normalizePageable(Pageable pageable) {

        int pageSize = Math.max(
                1,
                Math.min(pageable.getPageSize(), 100)
        );

        return PageRequest.of(
                pageable.getPageNumber(),
                pageSize,
                pageable.getSort()
        );
    }
}
