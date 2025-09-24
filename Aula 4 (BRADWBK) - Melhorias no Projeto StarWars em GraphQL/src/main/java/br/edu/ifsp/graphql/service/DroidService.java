package br.edu.ifsp.graphql.service;

import br.edu.ifsp.graphql.model.Droid;
import br.edu.ifsp.graphql.repository.DroidRepository;
import java.util.*;

public class DroidService {
    private final DroidRepository repository = new DroidRepository();

    public List<Droid> getAllDroids() {
        return repository.findAllDroids();
    }

    public Droid getDroidById(String id) {
        return repository.findDroidById(id);
    }

    public Droid createDroid(Droid droid) {
        repository.saveDroid(droid);
        return droid;
    }

    public Droid updateDroid(Droid droid) {
        repository.updateDroid(droid);
        return droid;
    }

    public boolean deleteDroid(String id) {
        repository.deleteDroid(id);
        return true;
    }
}
