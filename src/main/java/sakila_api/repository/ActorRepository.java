package sakila_api.repository;

import sakila_api.entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActorRepository extends JpaRepository<Actor, Short> {

    List<Actor> findByLastNameContainingIgnoreCase(String lastName);
}