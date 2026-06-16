package br.com.alura.demo.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DadosSerie {
    private Integer totalTemporadas;
    private String titulo, avaliacao, genero, atores, poster, sinopse;

    @JsonCreator
    public DadosSerie(@JsonProperty("Title") String titulo,
                      @JsonProperty("totalSeasons") Integer totalTemporadas,
                      @JsonProperty("imdbRating") String avaliacao,
                      @JsonProperty("Genre")String genero,
                      @JsonProperty("Actors")String atores,
                      @JsonProperty("Poster")String poster,
                      @JsonProperty("Plot")String sinopse) {
        this.titulo = titulo;
        this.totalTemporadas = totalTemporadas;
        this.avaliacao = avaliacao;
        this.genero = genero;
        this.atores = atores;
        this.poster = poster;
        this.sinopse = sinopse;
    }

    @JsonProperty("Title")
    public String getTitulo() {
        return titulo;
    }

    @JsonProperty("totalSeasons")
    public Integer getTotalTemporadas() {
        return totalTemporadas;
    }

    @JsonProperty("imdbRating")
    public String getAvaliacao() {
        return avaliacao;
    }
    @JsonProperty("Genre")
    public String getGenero() {
        return genero;
    }
    @JsonProperty("Actors")
    public String getAtores() {
        return atores;
    }
    @JsonProperty("Poster")
    public String getPoster() {
        return poster;
    }
    @JsonProperty("Plot")
    public String getSinopse() {
        return sinopse;
    }

    @Override
    public String toString() {
        return "DadosSerie{" +
                "titulo='" + titulo + '\'' +
                ", totalTemporadas=" + totalTemporadas +
                ", avaliacao='" + avaliacao + '\'' +
                '}';
    }
}