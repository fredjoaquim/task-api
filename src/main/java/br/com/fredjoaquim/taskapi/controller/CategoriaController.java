package br.com.fredjoaquim.taskapi.controller;

import br.com.fredjoaquim.taskapi.model.Categoria;
import br.com.fredjoaquim.taskapi.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import br.com.fredjoaquim.taskapi.model.Task;
import java.util.List;
import br.com.fredjoaquim.taskapi.dto.CategoriaRequest;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public Categoria criar (@Valid @RequestBody CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.nome());
        return categoriaService.criar(categoria);
    }

    @GetMapping("/{id}")
    public Categoria buscarPorId(@PathVariable Long id){
        return categoriaService.buscarPorId(id);
    }

    @GetMapping("/{id}/quantidade")
    public Long contarTarefas(@PathVariable Long id){
        return categoriaService.contarTarefas(id);
    }

    @GetMapping("/{id}/tarefas")
    public List<Task> buscarTarefasPorCategoria(@PathVariable Long id) {
        return categoriaService.buscarTarefasPorCategoria(id);
    }

}
