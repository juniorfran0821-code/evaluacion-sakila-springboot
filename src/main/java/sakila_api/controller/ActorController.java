package sakila_api.controller;

import sakila_api.entity.Actor;
import sakila_api.service.ActorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/actores")
@Tag(name = "Actor", description = "Operaciones CRUD sobre la tabla actor de Sakila")
public class ActorController {

    @Autowired
    private ActorService actorService;

    @Operation(summary = "Listar todos los actores")
    @GetMapping
    public List<Actor> listarTodos() {
        return actorService.listarTodos();
    }

    @Operation(summary = "Buscar un actor por identificador")
    @GetMapping("/{id}")
    public ResponseEntity<Actor> buscarPorId(@PathVariable Short id) {
        Actor actor = actorService.buscarPorId(id);
        return ResponseEntity.ok(actor);
    }

    @Operation(summary = "Registrar un nuevo actor")
    @PostMapping
    public ResponseEntity<Actor> guardar(@RequestBody Actor actor) {
        Actor nuevoActor = actorService.guardar(actor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoActor);
    }

    @Operation(summary = "Actualizar un actor existente")
    @PutMapping("/{id}")
    public ResponseEntity<Actor> actualizar(@PathVariable Short id, @RequestBody Actor actor) {
        Actor actorActualizado = actorService.actualizar(id, actor);
        return ResponseEntity.ok(actorActualizado);
    }

    @Operation(summary = "Eliminar un actor existente")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Short id) {
        actorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar actores por apellido")
    @GetMapping("/buscar")
    public List<Actor> buscarPorApellido(@RequestParam String apellido) {
        return actorService.buscarPorApellido(apellido);
    }
}