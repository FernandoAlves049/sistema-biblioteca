package br.com.biblioteca.fernando.sistema_biblioteca.controller;

import br.com.biblioteca.fernando.sistema_biblioteca.model.Autor;
import br.com.biblioteca.fernando.sistema_biblioteca.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

    private final AutorRepository autorRepository;

    @GetMapping
    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Autor cadastrarAutor(@RequestBody Autor autor) {
        return autorRepository.save(autor);
    }
}
