package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Livro;
import com.exemplo.biblioteca.repository.BibliotecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository) {
        this.bibliotecaRepository = bibliotecaRepository;
    }

    public Livro atualizarLivro(Long id, Livro livroAtualizado) {
        Livro livroExistente = buscarPorId(id);

        livroExistente.setTitulo(livroAtualizado.getTitulo());
        livroExistente.setAutor(livroAtualizado.getAutor());
        livroExistente.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
        livroExistente.setIsbn(livroAtualizado.getIsbn());
        livroExistente.setDisponivel(livroAtualizado.getDisponivel());

        return bibliotecaRepository.save(livroExistente);
    }

    public Livro cadastrarLivro(Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Título do livro não pode ser vazio");
        }
        if (livro.getAnoPublicacao() == null || livro.getAnoPublicacao() <= 1500) {
            throw new ResponseStatusException(BAD_REQUEST, "Ano de publicação deve ser maior que 1500");
        }
        if (livro.getDisponivel() == null) {
            livro.setDisponivel(true);
        }
        return bibliotecaRepository.save(livro);
    }

    public List<Livro> listarTodos() {
        return bibliotecaRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return bibliotecaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Livro não encontrado"));
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Parâmetro título é obrigatório");
        }
        return bibliotecaRepository.findByTitulo(titulo);
    }

    public void removerLivro(Long id) {
        buscarPorId(id);
        bibliotecaRepository.deleteById(id);
    }

    public Livro alterarDisponibilidade(Long id, Boolean disponivel) {
        Livro livro = buscarPorId(id);
        livro.setDisponivel(disponivel);
        return bibliotecaRepository.save(livro);
    }

    public List<Livro> buscarPorAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Autor é obrigatório");
        }
        return bibliotecaRepository.findByAutor(autor);
    }

    public List<Livro> listarDisponiveis() {
        return bibliotecaRepository.findDisponiveis();
    }
}
