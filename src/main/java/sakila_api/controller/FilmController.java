package sakila_api.controller;

import sakila_api.entity.Film;
import sakila_api.service.FilmService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
@Tag(name = "Film", description = "Operaciones de consulta sobre la tabla film de Sakila")
public class FilmController {

    @Autowired
    private FilmService filmService;

    @Operation(summary = "Listar todas las películas")
    @GetMapping
    public List<Film> listarTodas() {
        return filmService.listarTodas();
    }

    @Operation(summary = "Buscar una película por identificador")
    @GetMapping("/{id}")
    public ResponseEntity<Film> buscarPorId(@PathVariable Short id) {
        Film film = filmService.buscarPorId(id);
        return ResponseEntity.ok(film);
    }

    @Operation(summary = "Buscar películas por título")
    @GetMapping("/buscar")
    public List<Film> buscarPorTitulo(@RequestParam String titulo) {
        return filmService.buscarPorTitulo(titulo);
    }
}