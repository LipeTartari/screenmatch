package br.com.alura.demo.dto;

import br.com.alura.demo.model.Categoria;

public record SerieDTO(Long id,
                       Integer totalTemporadas,
                       String titulo,
                       String atores,
                       String poster,
                       String sinopse,
                       Double avaliacao,
                       Categoria genero) {
}
