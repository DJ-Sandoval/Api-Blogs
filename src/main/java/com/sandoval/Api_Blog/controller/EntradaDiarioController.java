package com.sandoval.Api_Blog.controller;

import com.sandoval.Api_Blog.model.entity.EntradaDiario;
import com.sandoval.Api_Blog.service.IEntradaDiario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class EntradaDiarioController {
    @Autowired
    private IEntradaDiario iEntradaService;

    @PostMapping("/blog/create")
    public EntradaDiario createBlog(@RequestBody EntradaDiario entradaDiario) {
        return iEntradaService.save(entradaDiario);
    }

    @PutMapping("/blog/update")
    public EntradaDiario updateBlog(EntradaDiario entradaDiario) {
        return iEntradaService.save(entradaDiario);
    }

    @DeleteMapping("/blog/{id}")
    public void delete(@PathVariable Long id) {
        EntradaDiario blogDelete = iEntradaService.findById(id);
        iEntradaService.deleteDiario(blogDelete);
    }

    @GetMapping("blog/{id}")
    public EntradaDiario showById(@PathVariable Long id) {
        return iEntradaService.findById(id);
    }
}
