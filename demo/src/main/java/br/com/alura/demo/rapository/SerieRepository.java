package br.com.alura.demo.rapository;

import br.com.alura.demo.model.Categoria;
import br.com.alura.demo.model.Episodio;
import br.com.alura.demo.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SerieRepository extends JpaRepository<Serie, Long> {
       Optional<Serie> findByTituloContainingIgnoreCase(String nomeSerie);

       List<Serie> findByAtoresContainingIgnoreCaseAndAvaliacaoGreaterThanEqual(String nomeAtor, Double avaliacao);

       List<Serie> findTop5ByOrderByAvaliacaoDesc();

       List<Serie> findByGenero(Categoria categoria);

       //List<Serie> findByTotalTemporadasLessThanEqualAndAvaliacaoGreaterThanEqual(int totalTemporadas, Double avaliacao);
       //faz a mesma coisa com a de cima
       @Query("select s from Serie s WHERE s.totalTemporadas <= :totalTemporadas AND s.avaliacao >= :avaliacao")
       List<Serie> seriesPorTemporadaEAvaliacao(int totalTemporadas, Double avaliacao);

       @Query("select e FROM Serie s JOIN s.episodios e WHERE e.titulo ILIKE %:trechoEpisodio%")
       List<Episodio> episodioPorTrecho(String trechoEpisodio);
       //List<Episodio> findTop5BySerieOrderByAvaliacaoDesc(Serie serie);
       @Query("select e FROM Serie s JOIN s.episodios e WHERE s=:serie ORDER BY e.avaliacao DESC LIMIT 5")
       List<Episodio> topEpisodiosPorSerie(Serie serie);
       @Query("select e FROM Serie s JOIN s.episodios e WHERE s=:serie AND YEAR(e.dataLancamento)>= :anoLancamento")
       List<Episodio> episodioPorSerieEAno(Serie serie, int anoLancamento);

       @Query("SELECT s FROM Serie s " +
               "JOIN s.episodios e " +
               "GROUP BY s " +
               "ORDER BY MAX(e.dataLancamento) DESC LIMIT 5")
       List<Serie> lancamentosMaisRecentes();

       //List<Serie> findTop5ByOrderByEpisodiosDataLancamento();

       @Query("SELECT e FROM Serie s JOIN s.episodios e WHERE s.id = :id AND e.temporada = :numero")
       List<Episodio> obterEpisodiosPorTemporada(Long id, Long numero);
}
