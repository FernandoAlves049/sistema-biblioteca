package br.com.biblioteca.fernando.sistema_biblioteca.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "membro")
public class Membro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_membro")
    private Long id;

    private String nome;

    private String email;

    private String endereco;

    private String telefone;

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;

    public void realizarEmprestimo() {
        // Business logic orchestrated by service, entity hook available if needed
    }

    public void devolverLivro() {
        // Business logic orchestrated by service, entity hook available if needed
    }
}
