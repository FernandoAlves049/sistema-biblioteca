package br.com.biblioteca.fernando.sistema_biblioteca.repository;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroRepository extends JpaRepository<Membro, Long> {
}
