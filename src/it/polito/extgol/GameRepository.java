package it.polito.extgol;

import jakarta.persistence.EntityManager;

// provides a repository for managing game instances and their operations for Game entities
public class GameRepository extends GenericExtGOLRepository<Game, Long> {
    public GameRepository() {
        super(Game.class);
    }

    public Game load(EntityManager em, Long id) {
        // load the game from rep and fetch immediately generations + event schedule
        Game game = em.find(Game.class, id);
        if (game != null) {
            // force loading of the collections (generations + event schedule)
            game.getGenerations().size();
            game.getEventMapInternal().size();
        }
        return game;
    }
}
