package br.com.alura.demo.principal;

import br.com.alura.demo.model.*;
import br.com.alura.demo.rapository.SerieRepository;
import br.com.alura.demo.service.ConsumoAPI;
import br.com.alura.demo.service.ConverteDados;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    private Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=302a07b3&t=";
    private SerieRepository repository;
    private Optional<Serie> serieBusca;
    private List<Serie> series;
    public Principal(SerieRepository repository) {
        this.repository = repository;
    }


    public void exibeMenu() {

        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Buscar séries
                    2 - Buscar episódios
                    3 - Listar Series
                    4 - Buscar serie por titulo
                    5 - Buscar serie por ator
                    6 - Top 5 Series
                    7 - Buscar por categoria
                    8 - Filtrar Serie
                    9 - Buscar Episodio Por Trecho
                    10 - Top5 Episodios
                    11 - Episodios depois de uma data
                    
                    0 - Sair                                 
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarSerieWeb();
                    break;
                case 2:
                    buscarEpisodioPorSerie();
                    break;
                case 3:
                    listarSeriesBuscadas();
                    break;
                case 4:
                    buscarSeriePorTitulo();
                    break;
                case 5:
                    buscaSeriePorAtor();
                    break;
                case  6:
                    buscaSerieTop5();
                    break;
                case 7:
                    buscaSerieCategoria();
                    break;
                case 8:
                    filtrarSeries();
                    break;
                case 9:
                    buscarEpisodioPorTrecho();
                    break;
                case 10:
                    Top5Episodios();
                    break;
                case 11:
                    buscarEpisodioDepoisDeUmaData();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }



    private void buscarSerieWeb() {
        DadosSerie dados = getDadosSerie();
        Serie serie = new Serie(dados);
        //dadosSeries.add(dados);
        repository.save(serie);
        System.out.println(dados);
    }

    private DadosSerie getDadosSerie() {
        System.out.println("Digite o nome da série para busca");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        return dados;
    }

    private void buscarEpisodioPorSerie(){
        listarSeriesBuscadas();
        System.out.println("\nqual a serie vc quer ver os eps: ");
        var nomeSerie = leitura.nextLine();

        serieBusca = repository.findByTituloContainingIgnoreCase(nomeSerie);

        if(serieBusca.isPresent()){
            var serieEncontrada = serieBusca.get();
            List<DadosTemporada> temporadas = new ArrayList<>();
            for (int i = 1; i <= serieEncontrada.getTotalTemporadas(); i++) {
                var json = consumo.obterDados(ENDERECO +
                        serieEncontrada.getTitulo().replace(" ", "+") + "&season=" + i + API_KEY);
                DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
                temporadas.add(dadosTemporada);
            }
            temporadas.forEach(System.out::println);

            List<Episodio> episodios = temporadas.stream()
                    .flatMap(d -> d.getEpisodios().stream()
                            .map(e -> new Episodio(d.getNumero(), e)))
                    .collect(Collectors.toList());
            serieEncontrada.setEpisodios(episodios);
            repository.save(serieEncontrada);
        }else {
            System.out.println("serie nao encontrada!");
        }
    }
    private void buscaSeriePorAtor(){
        System.out.println("qual o nome do ator para serie: ");
        var nomeAtor = leitura.nextLine();
        System.out.println("avaliação a partir de qual valor?");
        var avaliacao = leitura.nextDouble();

        List<Serie> seriesEncontradas =
                repository.findByAtoresContainingIgnoreCaseAndAvaliacaoGreaterThanEqual(nomeAtor, avaliacao);

        System.out.println("serie em que  "+nomeAtor+" trabalhou: ");
        seriesEncontradas.forEach(s -> System.out.println(s.getTitulo()+ " avaliação: "+s.getAvaliacao()));

    }
    private void buscaSerieTop5(){
        List<Serie> top5Serie = repository.findTop5ByOrderByAvaliacaoDesc();
        top5Serie
                .forEach(s -> System.out.println(s.getTitulo()+ " avaliação: "+s.getAvaliacao()));
    }
    private void buscaSerieCategoria(){
        System.out.println("deseja busca por qual genero: ");
        var buscaGenero = leitura.nextLine();
        Categoria categoria = Categoria.fromPortugues(buscaGenero);
        List<Serie> seriesCategoria = repository.findByGenero(categoria);
        System.out.println("series da categoria: "+buscaGenero);
        seriesCategoria.forEach(System.out::println);

    }
    private void filtrarSeries(){
        System.out.println("diga a serie com o maximo de temporada");
        var totalTemporadas = leitura.nextInt();
        System.out.println("avaliação a partir de qual valor?");
        var avaliacao = leitura.nextDouble();
        List<Serie> filtroSerie = repository.seriesPorTemporadaEAvaliacao(totalTemporadas, avaliacao);
        System.out.println("-Serie filtradas-");
        filtroSerie.forEach(s -> System.out.println(s.getTitulo()+ " avaliação: "+s.getAvaliacao()));
    }
    private void listarSeriesBuscadas(){
        series = repository.findAll();
        series.stream()
                .sorted(Comparator.comparing(Serie::getGenero))
                .forEach(System.out::println);
    }
    private void buscarSeriePorTitulo(){
        System.out.println("digite a titulo da serie: ");
        var nomeSerie = leitura.nextLine();

        serieBusca = repository.findByTituloContainingIgnoreCase(nomeSerie);

        if (serieBusca.isPresent()){
            System.out.println("dados da serie: "+serieBusca.get());
        }else {
            System.out.println("serie nao encontrada");
        }
    }
    private void buscarEpisodioPorTrecho(){
        System.out.println("qual o nome do ep que vc quer buscar? ");
        var trechoEpisodio = leitura.nextLine();
        List<Episodio> episodiosEncontrados = repository.episodioPorTrecho(trechoEpisodio);
        episodiosEncontrados.forEach(e -> System.out.printf("Serie: %s Temporada %s - Episódio %s - %s\n",
                e.getSerie().getTitulo(), e.getTemporada(), e.getNumeroEpisodio(), e.getTitulo()));
    }
    private void Top5Episodios(){
        buscarSeriePorTitulo();
        if(serieBusca.isPresent()){
            Serie serie = serieBusca.get();
            List<Episodio> topEpisodios = repository.topEpisodiosPorSerie(serie);
            topEpisodios.forEach(e -> System.out.printf("Serie: %s Temporada %s - Episódio %s - %s Avaliação %s\n",
                    e.getSerie().getTitulo(), e.getTemporada(), e.getNumeroEpisodio(), e.getTitulo(), e.getAvaliacao()));
        }


    }
    private void buscarEpisodioDepoisDeUmaData() {
        buscarSeriePorTitulo();
        if(serieBusca.isPresent()){
            Serie serie = serieBusca.get();
            System.out.println("digite o ano limite de lançamento");
            var anoLancamento = leitura.nextInt();
            leitura.nextLine();

            List<Episodio> episodiosAno = repository.episodioPorSerieEAno(serie, anoLancamento);
            episodiosAno.forEach(System.out::println);
        }
    }
}


