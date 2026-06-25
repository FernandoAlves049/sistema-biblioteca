package br.com.biblioteca.fernando.sistema_biblioteca.service;

import br.com.biblioteca.fernando.sistema_biblioteca.exception.ResourceNotFoundException;
import br.com.biblioteca.fernando.sistema_biblioteca.model.Membro;
import br.com.biblioteca.fernando.sistema_biblioteca.repository.MembroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MembroService {

    private final MembroRepository membroRepository;

    public List<Membro> listarTodos() {
        return membroRepository.findAll();
    }

    public Membro cadastrarMembro(Membro membro) {
        if (membro.getDataCadastro() == null) {
            membro.setDataCadastro(LocalDate.now());
        }
        return membroRepository.save(membro);
    }

    public Membro buscarPorId(Long id) {
        return membroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membro não encontrado com ID: " + id));
    }
}
