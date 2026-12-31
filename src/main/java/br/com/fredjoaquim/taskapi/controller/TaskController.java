package br.com.fredjoaquim.taskapi.controller;

import br.com.fredjoaquim.taskapi.model.Task;
import br.com.fredjoaquim.taskapi.service.TaskService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import br.com.fredjoaquim.taskapi.dto.TaskRequest;
import br.com.fredjoaquim.taskapi.model.Categoria;

@RestController
@RequestMapping("/tarefas")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task criar(@Valid @RequestBody TaskRequest request) {
        return taskService.criar(paraTask(request));
    }

    @PutMapping("/{id}")
    public Task atualizarTarefa(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
        return taskService.atualizarTarefa(id, paraTask(request));
    }

    private Task paraTask(TaskRequest request) {
        Task tarefa = new Task();
        tarefa.setTitulo(request.titulo());
        tarefa.setDescricao(request.descricao());
        tarefa.setConcluida(Boolean.TRUE.equals(request.concluida()));

        if (request.categoriaId() != null) {
            Categoria categoria = new Categoria();
            categoria.setId(request.categoriaId());
            tarefa.setCategoria(categoria);
        }

        return tarefa;
    }

    @GetMapping
    public List<Task> listar() {
        return taskService.listar();
    }

    @GetMapping("/{id}")
    public Task buscarPorId(@PathVariable Long id) {
        return taskService.buscarPorId(id);
    }
    
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        taskService.excluir(id);
    }
}