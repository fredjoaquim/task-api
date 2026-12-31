package br.com.fredjoaquim.taskapi.service;

import br.com.fredjoaquim.taskapi.model.Categoria;
import br.com.fredjoaquim.taskapi.model.Task;
import br.com.fredjoaquim.taskapi.repository.TaskRepository;
import br.com.fredjoaquim.taskapi.repository.CategoriaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final CategoriaRepository categoriaRepository;


    public TaskService(TaskRepository taskRepository, CategoriaRepository categoriaRepository) {
        this.taskRepository = taskRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public Task criar(Task tarefa) {
        validarCategoria(tarefa);
        return taskRepository.save(tarefa);
    }

    public List<Task> listar() {
        return taskRepository.findAll();
    }


    public Task buscarPorId(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tarefa não encontrada"
                ));
    }


    public Task atualizarTarefa(Long id, Task tarefa) {
        buscarPorId(id);
        validarCategoria(tarefa);
        tarefa.setId(id);
        return taskRepository.save(tarefa);
    }

    public void excluir(Long id) {
        buscarPorId(id);
        taskRepository.deleteById(id);
    }

    private void validarCategoria(Task tarefa) {
        if (tarefa.getCategoria() == null) {
            return;
        }

        Categoria categoria = categoriaRepository.findById(tarefa.getCategoria().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoria não encontrada"
                ));

        tarefa.setCategoria(categoria);
    }

}