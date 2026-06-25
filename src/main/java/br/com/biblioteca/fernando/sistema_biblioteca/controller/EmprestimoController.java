package br.com.biblioteca.fernando.sistema_biblioteca.controller;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Emprestimo;
import br.com.biblioteca.fernando.sistema_biblioteca.service.EmprestimoService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimos")
@RequiredArgsConstructor
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    @GetMapping
    public List<Emprestimo> listarTodos() {
        return emprestimoService.listarTodos();
    }

    @GetMapping("/ativos")
    public List<Emprestimo> listarAtivos() {
        return emprestimoService.listarAtivos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Emprestimo realizarEmprestimo(@RequestBody EmprestimoRequestDTO dto) {
        return emprestimoService.realizarEmprestimo(dto.getMembroId(), dto.getLivroId());
    }

    @PutMapping("/{id}/devolver")
    public Emprestimo devolverEmprestimo(@PathVariable Long id) {
        return emprestimoService.devolverEmprestimo(id);
    }

    @Data
    public static class EmprestimoRequestDTO {
        private Long membroId;
        private Long livroId;
    }
}
