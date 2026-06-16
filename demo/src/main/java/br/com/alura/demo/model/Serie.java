package br.com.alura.demo.model;

import br.com.alura.demo.service.ConsultaChatGPT;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

@Entity
@Table(name = "series")
public class Serie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer totalTemporadas;
    private String titulo, atores, poster, sinopse;
    private Double avaliacao;
    @Enumerated(EnumType.STRING)
    private Categoria genero;
    @OneToMany(mappedBy = "serie", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Episodio> episodios = new ArrayList<>();

    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public void setEpisodios(List<Episodio> episodios) {
        episodios.forEach(e -> e.setSerie(this));
        this.episodios = episodios;
    }

    public Serie(){}

    public Serie(DadosSerie dadosSerie) {
        this.totalTemporadas = dadosSerie.getTotalTemporadas();
        this.titulo = dadosSerie.getTitulo();
        this.atores = dadosSerie.getAtores();
        this.poster = dadosSerie.getPoster();
        //traduz a sinopse e o .trim é para nao ter nenhum caracter faltando e nao ter quebra de linha.
        this.sinopse = ConsultaChatGPT.obterTraducao(dadosSerie.getSinopse().trim());
        //transformando avaliação sttring para double
        this.avaliacao = OptionalDouble.of(Double.valueOf(dadosSerie.getAvaliacao())).orElse(0);
        //aqui pega apenas uma dos generos do enum(da API estava mandando 3 generos a serie)
        this.genero = Categoria.fromString(dadosSerie.getGenero().split(",")[0].trim());
    }

    public Long getId() {
        return id;
    }

    public Integer getTotalTemporadas() {
        return totalTemporadas;
    }

    public Categoria getGenero() {
        return genero;
    }

    public Double getAvaliacao() {
        return avaliacao;
    }

    public String getSinopse() {
        return sinopse;
    }

    public String getAtores() {
        return atores;
    }

    public String getPoster() {
        return poster;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return
                " genero=" + genero+
                " |totalTemporadas= " + totalTemporadas +
                " |titulo= " + titulo + '\'' +
                " |atores= " + atores + '\'' +
                " |poster= " + poster + '\'' +
                " |avaliacao= " + avaliacao +'\''+
                       " |episodios= " + episodios + '\''+
                " |sinopse= " + sinopse + '\'';

    }
}
