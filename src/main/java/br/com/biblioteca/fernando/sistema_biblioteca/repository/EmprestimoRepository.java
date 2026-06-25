package br.com.biblioteca.fernando.sistema_biblioteca.repository;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Emprestimo;
import br.com.biblioteca.fernando.sistema_biblioteca.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    long countByMembroAndDataDevolucaoIsNull(Membro membro);
    List<Emprestimo> findByDataDevolucaoIsNull();
}
