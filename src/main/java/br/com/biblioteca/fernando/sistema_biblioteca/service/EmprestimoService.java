package br.com.biblioteca.fernando.sistema_biblioteca.service;

import br.com.biblioteca.fernando.sistema_biblioteca.exception.BusinessException;
import br.com.biblioteca.fernando.sistema_biblioteca.exception.ResourceNotFoundException;
import br.com.biblioteca.fernando.sistema_biblioteca.model.Emprestimo;
import br.com.biblioteca.fernando.sistema_biblioteca.model.Livro;
import br.com.biblioteca.fernando.sistema_biblioteca.model.Membro;
import br.com.biblioteca.fernando.sistema_biblioteca.model.StatusLivro;
import br.com.biblioteca.fernando.sistema_biblioteca.repository.EmprestimoRepository;
import br.com.biblioteca.fernando.sistema_biblioteca.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final LivroService livroService;
    private final MembroService membroService;
    private final LivroRepository livroRepository;

    public List<Emprestimo> listarAtivos() {
        return emprestimoRepository.findByDataDevolucaoIsNull();
    }

    public List<Emprestimo> listarTodos() {
        return emprestimoRepository.findAll();
    }

    @Transactional
    public Emprestimo realizarEmprestimo(Long membroId, Long livroId) {
        Membro membro = membroService.buscarPorId(membroId);
        Livro livro = livroService.buscarPorId(livroId);

        // Regra 1 - Limite de Empréstimos por Membro
        long ativos = emprestimoRepository.countByMembroAndDataDevolucaoIsNull(membro);
        if (ativos >= 3) {
            throw new BusinessException("O membro atingiu o limite máximo de 3 empréstimos ativos.");
        }

        // Regra 2 - Controle de Disponibilidade do Livro
        if (livro.getStatus() != StatusLivro.DISPONIVEL) {
            throw new BusinessException("O livro selecionado não está disponível para empréstimo.");
        }

        // Realiza o empréstimo
        livro.emprestar();
        membro.realizarEmprestimo(); // hook na entidade
        
        livroRepository.save(livro);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setMembro(membro);
        emprestimo.setDataEmprestimo(LocalDate.now());

        return emprestimoRepository.save(emprestimo);
    }

    @Transactional
    public Emprestimo devolverEmprestimo(Long emprestimoId) {
        Emprestimo emprestimo = emprestimoRepository.findById(emprestimoId)
                .orElseThrow(() -> new ResourceNotFoundException("Empréstimo não encontrado."));

        if (emprestimo.getDataDevolucao() != null) {
            throw new BusinessException("Este empréstimo já foi devolvido.");
        }

        emprestimo.setDataDevolucao(LocalDate.now());

        Livro livro = emprestimo.getLivro();
        livro.devolver();
        emprestimo.getMembro().devolverLivro(); // hook na entidade

        livroRepository.save(livro);
        return emprestimoRepository.save(emprestimo);
    }
}
