// StarWarController.java
package br.edu.ifsp.graphql.controller;

import br.edu.ifsp.graphql.model.*;
import br.edu.ifsp.graphql.model.Character;
import br.edu.ifsp.graphql.service.*;

import java.util.*;

public class StarWarController implements GraphQLQueryResolver, GraphQLMutationResolver {
    private final HumanService humanService = new HumanService();
    private final DroidService droidService = new DroidService();
    private final StarshipService starshipService = new StarshipService();

    // ================== QUERIES ==================
    public List<Human> humans() {
        return humanService.getAllHumans();
    }

    public List<Starship> starships() {
        return starshipService.getAllStarships();
    }

    public Character character(String id) {
        Human human = humanService.getHumanById(id);
        if (human != null) return human;
        Droid droid = droidService.getDroidById(id);
        if (droid != null) return droid;
        return null;
    }

    // ================== MUTATIONS ==================
    public Human createHuman(String id, String name, Float height) {
        Human human = new Human(id, name, null, null, height);
        return humanService.createHuman(human);
    }

    public Droid createDroid(String id, String name, String primaryFunction) {
        Droid droid = new Droid(id, name, null, null, primaryFunction);
        return droidService.createDroid(droid);
    }

    public Starship createStarship(int id, String name, Float length) {
        Starship starship = new Starship(id, name, length);
        return starshipService.createStarship(starship);
    }

    public Character addFriend(String characterId, String friendId) {
        Character character = character(characterId);
        Character friend = character(friendId);
        if (character != null && friend != null) {
            character.getFriends().add(friend);
        }
        return character;
    }
}
