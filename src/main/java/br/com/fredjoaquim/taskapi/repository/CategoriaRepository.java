package br.com.fredjoaquim.taskapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.fredjoaquim.taskapi.model.Categoria;


public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
