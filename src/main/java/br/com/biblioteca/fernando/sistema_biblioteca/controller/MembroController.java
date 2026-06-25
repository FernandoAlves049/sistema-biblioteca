package br.com.biblioteca.fernando.sistema_biblioteca.controller;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Membro;
import br.com.biblioteca.fernando.sistema_biblioteca.service.MembroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/membros")
@RequiredArgsConstructor
public class MembroController {

    private final MembroService membroService;

    @GetMapping
    public List<Membro> listarTodos() {
        return membroService.listarTodos();
    }

    @GetMapping("/{id}")
    public Membro buscarPorId(@PathVariable Long id) {
        return membroService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Membro cadastrarMembro(@RequestBody Membro membro) {
        return membroService.cadastrarMembro(membro);
    }
}
