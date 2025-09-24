package br.edu.ifsp.graphql.service;

import br.edu.ifsp.graphql.model.Starship;
import br.edu.ifsp.graphql.repository.StarshipRepository;
import java.util.*;

public class StarshipService {
    private final StarshipRepository repository = new StarshipRepository();

    public List<Starship> getAllStarships() {
        return repository.findAllStarships();
    }

    public Starship getStarshipById(String id) {
        return repository.findStarshipById(id);
    }

    public Starship createStarship(Starship starship) {
        repository.saveStarship(starship);
        return starship;
    }

    public Starship updateStarship(Starship starship) {
        repository.updateStarship(starship);
        return starship;
    }

    public boolean deleteStarship(String id) {
        repository.deleteStarship(id);
        return true;
    }
}
