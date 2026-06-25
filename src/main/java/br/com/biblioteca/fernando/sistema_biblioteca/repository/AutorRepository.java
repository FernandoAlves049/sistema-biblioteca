package br.com.biblioteca.fernando.sistema_biblioteca.repository;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
