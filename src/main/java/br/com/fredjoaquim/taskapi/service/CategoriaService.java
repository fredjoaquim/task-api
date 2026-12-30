package br.com.fredjoaquim.taskapi.service;

import br.com.fredjoaquim.taskapi.model.Categoria;
import br.com.fredjoaquim.taskapi.model.Task;
import br.com.fredjoaquim.taskapi.repository.CategoriaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import br.com.fredjoaquim.taskapi.repository.TaskRepository;

import java.util.List;


@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final TaskRepository taskRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, TaskRepository taskRepository) {
        this.categoriaRepository = categoriaRepository;
        this.taskRepository = taskRepository;
    }

    public Categoria criar (Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoria não encontrada"
                ));
    }

    @Transactional(readOnly = true)
    public Long contarTarefas(Long id) {
        Categoria categoria = buscarPorId(id);
        return taskRepository.countByCategoria_Id(id);
    }

    @Transactional(readOnly = true)
    public List<Task> buscarTarefasPorCategoria(Long categoriaId) {
        buscarPorId(categoriaId);
        return taskRepository.buscarPorCategoria(categoriaId);
    }

}
