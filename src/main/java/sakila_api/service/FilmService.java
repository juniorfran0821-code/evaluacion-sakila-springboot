package sakila_api.service;

import sakila_api.entity.Film;
import sakila_api.exception.RecursoNoEncontradoException;
import sakila_api.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    public List<Film> listarTodas() {
        return filmRepository.findAll();
    }

    public Film buscarPorId(Short id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "La película con id " + id + " no existe"));
    }

    public List<Film> buscarPorTitulo(String titulo) {
        return filmRepository.findByTitleContainingIgnoreCase(titulo);
    }
}