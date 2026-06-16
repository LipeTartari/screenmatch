package br.com.alura.demo.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DadosEpisodio{
    private String nome, avaliacao, data;
    private Integer numero;

    @JsonCreator
    public DadosEpisodio(@JsonProperty("Title") String nome,
                         @JsonProperty("imdbRating") String avaliacao,
                         @JsonProperty("Released") String data,
                         @JsonProperty("Episode") Integer numero) {
        this.nome = nome;
        this.avaliacao = avaliacao;
        this.data = data;
        this.numero = numero;
    }
    @JsonProperty("Title")
    public String getNome() {
        return nome;
    }

    public String getAvaliacao() {
        return avaliacao;
    }

    public String getData() {
        return data;
    }

    public Integer getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "DadosEpisodio{" +
                "titulo='" + nome + '\'' +
                ", episodio=" + numero +
                ", avaliacao='" + avaliacao +
                ", data de lançamento= "+data+'\'' +
                '}';
    }
}
