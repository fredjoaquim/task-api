package br.com.fredjoaquim.taskapi.repository;

import br.com.fredjoaquim.taskapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    long countByCategoria_Id(Long categoriaId);


    @Query("SELECT t FROM Task t WHERE t.concluida = false")
    List<Task> buscarPendentes();


    @Query("SELECT t FROM Task t WHERE t.categoria.id = :categoriaId")
    List<Task> buscarPorCategoria(@Param("categoriaId") Long categoriaId);

}