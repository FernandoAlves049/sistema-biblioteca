package br.com.biblioteca.fernando.sistema_biblioteca.config;

import br.com.biblioteca.fernando.sistema_biblioteca.model.*;
import br.com.biblioteca.fernando.sistema_biblioteca.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;
    private final LivroRepository livroRepository;
    private final MembroRepository membroRepository;

    @Override
    public void run(String... args) throws Exception {
        if (autorRepository.count() == 0) {
            System.out.println("Populando banco de dados com dados iniciais expandidos...");

            // Categorias
            Categoria c1 = new Categoria(); c1.setNome("Fantasia"); c1.setDescricao("Livros com elementos mágicos ou sobrenaturais");
            Categoria c2 = new Categoria(); c2.setNome("Ficção Científica"); c2.setDescricao("Ficção baseada em ciência e tecnologia");
            Categoria c3 = new Categoria(); c3.setNome("Literatura Clássica"); c3.setDescricao("Obras literárias de grande valor histórico");
            Categoria c4 = new Categoria(); c4.setNome("Romance"); c4.setDescricao("Histórias de amor e drama");
            Categoria c5 = new Categoria(); c5.setNome("Terror"); c5.setDescricao("Histórias assustadoras e suspense");
            categoriaRepository.saveAll(List.of(c1, c2, c3, c4, c5));

            // Autores
            Autor a1 = new Autor(); a1.setNome("J.R.R. Tolkien"); a1.setNacionalidade("Britânico"); a1.setDataNascimento(LocalDate.of(1892, 1, 3));
            Autor a2 = new Autor(); a2.setNome("George Orwell"); a2.setNacionalidade("Britânico"); a2.setDataNascimento(LocalDate.of(1903, 6, 25));
            Autor a3 = new Autor(); a3.setNome("Machado de Assis"); a3.setNacionalidade("Brasileiro"); a3.setDataNascimento(LocalDate.of(1839, 6, 21));
            Autor a4 = new Autor(); a4.setNome("Jane Austen"); a4.setNacionalidade("Britânica"); a4.setDataNascimento(LocalDate.of(1775, 12, 16));
            Autor a5 = new Autor(); a5.setNome("Stephen King"); a5.setNacionalidade("Americano"); a5.setDataNascimento(LocalDate.of(1947, 9, 21));
            autorRepository.saveAll(List.of(a1, a2, a3, a4, a5));

            // Membros
            Membro m1 = new Membro(); m1.setNome("João da Silva"); m1.setEmail("joao@email.com"); m1.setEndereco("Rua A, 123"); m1.setTelefone("11999999999"); m1.setDataCadastro(LocalDate.now());
            Membro m2 = new Membro(); m2.setNome("Maria Souza"); m2.setEmail("maria@email.com"); m2.setEndereco("Av B, 456"); m2.setTelefone("11988888888"); m2.setDataCadastro(LocalDate.now());
            Membro m3 = new Membro(); m3.setNome("Carlos Mendes"); m3.setEmail("carlos@email.com"); m3.setEndereco("Rua C, 789"); m3.setTelefone("11977777777"); m3.setDataCadastro(LocalDate.now().minusDays(10));
            Membro m4 = new Membro(); m4.setNome("Ana Paula"); m4.setEmail("ana@email.com"); m4.setEndereco("Av D, 101"); m4.setTelefone("11966666666"); m4.setDataCadastro(LocalDate.now().minusMonths(1));
            Membro m5 = new Membro(); m5.setNome("Lucas Santos"); m5.setEmail("lucas@email.com"); m5.setEndereco("Rua E, 202"); m5.setTelefone("11955555555"); m5.setDataCadastro(LocalDate.now().minusYears(1));
            membroRepository.saveAll(List.of(m1, m2, m3, m4, m5));

            // Livros
            Livro l1 = new Livro(); l1.setTitulo("O Senhor dos Anéis: A Sociedade do Anel"); l1.setIsbn("978-8533613379"); l1.setAnoPublicacao(1954); l1.setStatus(StatusLivro.DISPONIVEL); l1.setAutor(a1); l1.setCategoria(c1);
            Livro l2 = new Livro(); l2.setTitulo("1984"); l2.setIsbn("978-8535914849"); l2.setAnoPublicacao(1949); l2.setStatus(StatusLivro.DISPONIVEL); l2.setAutor(a2); l2.setCategoria(c2);
            Livro l3 = new Livro(); l3.setTitulo("Dom Casmurro"); l3.setIsbn("978-8508113222"); l3.setAnoPublicacao(1899); l3.setStatus(StatusLivro.DISPONIVEL); l3.setAutor(a3); l3.setCategoria(c3);
            Livro l4 = new Livro(); l4.setTitulo("O Hobbit"); l4.setIsbn("978-8533615540"); l4.setAnoPublicacao(1937); l4.setStatus(StatusLivro.DISPONIVEL); l4.setAutor(a1); l4.setCategoria(c1);
            Livro l5 = new Livro(); l5.setTitulo("A Revolução dos Bichos"); l5.setIsbn("978-8535909555"); l5.setAnoPublicacao(1945); l5.setStatus(StatusLivro.DISPONIVEL); l5.setAutor(a2); l5.setCategoria(c2);
            Livro l6 = new Livro(); l6.setTitulo("Orgulho e Preconceito"); l6.setIsbn("978-8544001820"); l6.setAnoPublicacao(1813); l6.setStatus(StatusLivro.DISPONIVEL); l6.setAutor(a4); l6.setCategoria(c4);
            Livro l7 = new Livro(); l7.setTitulo("O Iluminado"); l7.setIsbn("978-8556510020"); l7.setAnoPublicacao(1977); l7.setStatus(StatusLivro.DISPONIVEL); l7.setAutor(a5); l7.setCategoria(c5);
            Livro l8 = new Livro(); l8.setTitulo("It: A Coisa"); l8.setIsbn("978-8581050485"); l8.setAnoPublicacao(1986); l8.setStatus(StatusLivro.DISPONIVEL); l8.setAutor(a5); l8.setCategoria(c5);
            Livro l9 = new Livro(); l9.setTitulo("Razão e Sensibilidade"); l9.setIsbn("978-8544001844"); l9.setAnoPublicacao(1811); l9.setStatus(StatusLivro.DISPONIVEL); l9.setAutor(a4); l9.setCategoria(c4);
            Livro l10 = new Livro(); l10.setTitulo("Memórias Póstumas de Brás Cubas"); l10.setIsbn("978-8508146824"); l10.setAnoPublicacao(1881); l10.setStatus(StatusLivro.DISPONIVEL); l10.setAutor(a3); l10.setCategoria(c3);
            
            livroRepository.saveAll(List.of(l1, l2, l3, l4, l5, l6, l7, l8, l9, l10));

            System.out.println("Banco de dados populado com sucesso com dados expandidos.");
        }
    }
}
