package com.aluracursos.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosTemporadas(
                @JsonAlias("Season") Integer numero,
                @JsonAlias("Episodes") List<DatosEpisodio> episodios) {

        public Iterable<Serie> getEpisodios() {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'getEpisodios'");
        }

        public Integer getNumero() {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'getNumero'");
        }
}
