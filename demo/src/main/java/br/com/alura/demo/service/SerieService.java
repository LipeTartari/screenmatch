package br.com.alura.demo.service;

import br.com.alura.demo.dto.SerieDTO;
import br.com.alura.demo.model.Serie;
import br.com.alura.demo.rapository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SerieService {
    @Autowired
    private SerieRepository serieRepository;

    public List<SerieDTO> obterTodasAsSeries(){
        return converteDados(serieRepository.findAll());

    }

    public List<SerieDTO> obterTop5Series() {
        return converteDados(serieRepository.findTop5ByOrderByAvaliacaoDesc());

    }

    public List<SerieDTO> obterLancamentos() {
        return converteDados(serieRepository.findTop5ByOrderByEpisodiosDataLancamentoDesc());
    }

    public SerieDTO obterPorId(Long id) {
        Optional<Serie> serie = serieRepository.findById(id);
        if(serie.isPresent()){
            Serie s = serie.get();
            return new SerieDTO(s.getId(), s.getTotalTemporadas(),s.getTitulo(), s.getAtores(), s.getPoster(), s.getSinopse(), s.getAvaliacao(), s.getGenero());
        }
        return null;
    }

    private List<SerieDTO>converteDados(List<Serie> series){
        return series.stream()
                .map(s -> new SerieDTO(s.getId(), s.getTotalTemporadas(),s.getTitulo(), s.getAtores(), s.getPoster(), s.getSinopse(), s.getAvaliacao(), s.getGenero()))
                .collect(Collectors.toList());
    }
}
