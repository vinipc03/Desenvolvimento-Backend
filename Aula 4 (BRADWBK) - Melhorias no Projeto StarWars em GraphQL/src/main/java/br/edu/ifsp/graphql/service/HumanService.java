// HumanService.java
package br.edu.ifsp.graphql.service;

import br.edu.ifsp.graphql.model.Human;
import br.edu.ifsp.graphql.repository.HumanRepository;
import java.util.*;

public class HumanService {
    private final HumanRepository repository = new HumanRepository();

    public List<Human> getAllHumans() {
        return repository.findAllHumans();
    }

    public Human getHumanById(String id) {
        return repository.findHumanById(id);
    }

    public Human createHuman(Human human) {
        repository.saveHuman(human);
        return human;
    }

    public Human updateHuman(Human human) {
        repository.updateHuman(human);
        return human;
    }

    public boolean deleteHuman(String id) {
        repository.deleteHuman(id);
        return true;
    }
}
