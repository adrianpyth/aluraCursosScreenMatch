package com.aluracursos.screenmatch.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aluracursos.screenmatch.dto.EpisodioDTO;
import com.aluracursos.screenmatch.dto.SeriesDTO;
import com.aluracursos.screenmatch.model.Categoria;
import com.aluracursos.screenmatch.model.Serie;
import com.aluracursos.screenmatch.repository.SerieRepository;

@Service
public class SerieService {

    @Autowired
    private SerieRepository repository;

    public List<SeriesDTO> obtenerTodasLasSeries() {

        return convertirDatos(repository.findAll());
    }

    public List<SeriesDTO> obtenerTop5() {

        return convertirDatos(repository.findTop5ByOrderByEvaluacionDesc());

    }

    public List<SeriesDTO> obtenerLanzamientosMasRecientes() {
        return convertirDatos(repository.lanzamientosMasRecientes());
    }

    public SeriesDTO obtenerPorId(Long id) {
        Optional<Serie> serie = repository.findById(id);
        if (serie.isPresent()) {
            Serie s = serie.get();
            return new SeriesDTO(s.getId(), s.getTitulo(), s.getTotalTemporadas(), s.getEvaluacion(), s.getPoster(),
                    s.getGenero(), s.getActores(), s.getSinopsis());
        }
        return null;
    }

    public List<EpisodioDTO> obtenerTodasLasTemporadas(Long id) {
        Optional<Serie> serie = repository.findById(id);
        if (serie.isPresent()) {

            Serie s = serie.get();

            return s.getEpisodios().stream()
                    .map(e -> new EpisodioDTO(

                            e.getTemporada(),
                            e.getTitulo(),
                            e.getNumeroEpisodio()))
                    .collect(Collectors.toList());
        }
        return null;

    }

    public List<EpisodioDTO> obtenerTemporadasPorNumero(Long id, Long numeroTemporada) {

        return repository.obtenerTemporadasPorNumero(id, numeroTemporada).stream()
                .map(e -> new EpisodioDTO(e.getTemporada(), e.getTitulo(),
                        e.getNumeroEpisodio()))
                .collect(Collectors.toList());

    }

    public List<SeriesDTO> convertirDatos(List<Serie> serie) {

        return serie.stream()
                .map(s -> new SeriesDTO(
                        s.getId(),
                        s.getTitulo(),
                        s.getTotalTemporadas(),
                        s.getEvaluacion(),
                        s.getPoster(),
                        s.getGenero(),
                        s.getActores(),
                        s.getSinopsis()))
                .collect(Collectors.toList());

    }

    public List<SeriesDTO> obtenerSeriesPorCategoria(String nombreGenero) {
        // TODO Auto-generated method stub
        Categoria categoria = Categoria.fromEspanol(nombreGenero);
        return convertirDatos(repository.findByGenero(categoria));

    }

}
