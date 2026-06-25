package br.com.biblioteca.fernando.sistema_biblioteca.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "autor")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_autor")
    private Long id;

    private String nome;

    private String nacionalidade;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;
}
