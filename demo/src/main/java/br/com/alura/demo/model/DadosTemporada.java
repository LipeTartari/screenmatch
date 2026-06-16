package br.com.alura.demo.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

// Modifique a classe DadosTemporada para remover o campo episodios
@JsonIgnoreProperties(ignoreUnknown = true)
public class DadosTemporada {
    int numero;
    List<DadosEpisodio> episodios;
    @JsonCreator
    public DadosTemporada(@JsonProperty("Season")int numero,
                          @JsonProperty("Episodes")List<DadosEpisodio> episodios) {
        this.numero = numero;
        this.episodios = episodios;
    }

    public int getNumero() {
        return numero;
    }
    @JsonProperty("Episodes")
    public List<DadosEpisodio> getEpisodios() {
        return episodios;
    }

    @Override
    public String toString() {
        return "numero de temporadas: "+numero+" | e episodios: "+episodios;
    }


}