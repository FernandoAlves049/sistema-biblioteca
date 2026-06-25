package br.com.biblioteca.fernando.sistema_biblioteca.repository;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
