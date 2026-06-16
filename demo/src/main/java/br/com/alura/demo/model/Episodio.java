package br.com.alura.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
@Entity
@Table(name = "episodios")
public class Episodio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer temporada,numeroEpisodio;
    private LocalDate dataLancamento;
    private String titulo;
    private Double avaliacao;
    @ManyToOne
    private Serie serie;

    public Episodio(){}

    public Episodio(Integer numeroTemporada, DadosEpisodio dadosEpisodio) {
        this.temporada = numeroTemporada;
        this.titulo = dadosEpisodio.getNome();
        this.numeroEpisodio = dadosEpisodio.getNumero();
        try {
            this.avaliacao = Double.valueOf(dadosEpisodio.getAvaliacao());
        }catch (NumberFormatException e) {
            this.avaliacao = 0.0;
        }
        try {
            this.dataLancamento = LocalDate.parse(dadosEpisodio.getData());
        }catch (DateTimeParseException e){
            this.dataLancamento = null;
        }
    }

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getTemporada() {
        return temporada;
    }

    public Integer getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public String getTitulo() {
        return titulo;
    }

    public Double getAvaliacao() {
        return avaliacao;
    }

    @Override
    public String toString() {
        return "Episodio{" +
                "temporada=" + temporada +
                ", numeroEpisodio=" + numeroEpisodio +
                ", dataLancamento=" + dataLancamento +
                ", titulo='" + titulo + '\'' +
                ", avaliacao=" + avaliacao +
                '}';
    }
}
