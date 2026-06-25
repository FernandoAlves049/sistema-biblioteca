package br.com.biblioteca.fernando.sistema_biblioteca.service;

import br.com.biblioteca.fernando.sistema_biblioteca.exception.ResourceNotFoundException;
import br.com.biblioteca.fernando.sistema_biblioteca.model.Livro;
import br.com.biblioteca.fernando.sistema_biblioteca.model.StatusLivro;
import br.com.biblioteca.fernando.sistema_biblioteca.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro cadastrarLivro(Livro livro) {
        if (livro.getStatus() == null) {
            livro.setStatus(StatusLivro.DISPONIVEL);
        }
        return livroRepository.save(livro);
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com ID: " + id));
    }
}
