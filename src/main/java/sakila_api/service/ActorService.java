package sakila_api.service;

import sakila_api.entity.Actor;
import sakila_api.exception.RecursoNoEncontradoException;
import sakila_api.exception.ValidacionException;
import sakila_api.repository.ActorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActorService {

    @Autowired
    private ActorRepository actorRepository;

    public List<Actor> listarTodos() {
        return actorRepository.findAll();
    }

    public Actor buscarPorId(Short id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El actor con id " + id + " no existe"));
    }

    public Actor guardar(Actor actor) {
        validarActor(actor);
        actor.setLastUpdate(LocalDateTime.now());
        return actorRepository.save(actor);
    }

    public Actor actualizar(Short id, Actor actorActualizado) {
        validarActor(actorActualizado);

        Actor actorExistente = actorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El actor con id " + id + " no existe"));

        actorExistente.setFirstName(actorActualizado.getFirstName());
        actorExistente.setLastName(actorActualizado.getLastName());
        actorExistente.setLastUpdate(LocalDateTime.now());

        return actorRepository.save(actorExistente);
    }

    public void eliminar(Short id) {
        Actor actorExistente = actorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El actor con id " + id + " no existe"));

        actorRepository.delete(actorExistente);
    }

    public List<Actor> buscarPorApellido(String apellido) {
        return actorRepository.findByLastNameContainingIgnoreCase(apellido);
    }

    private void validarActor(Actor actor) {
        if (actor.getFirstName() == null || actor.getFirstName().trim().isEmpty()) {
            throw new ValidacionException("El nombre del actor no puede estar vacío");
        }
        if (actor.getLastName() == null || actor.getLastName().trim().isEmpty()) {
            throw new ValidacionException("El apellido del actor no puede estar vacío");
        }
    }
}