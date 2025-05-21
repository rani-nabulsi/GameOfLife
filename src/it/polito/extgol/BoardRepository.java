package it.polito.extgol;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.Optional;

/**
 * Repository class for managing Board entities in the database.
 * Extends GenericExtGOLRepository to provide basic CRUD operations and custom queries.
 */
public class BoardRepository extends GenericExtGOLRepository<Board, Integer> {
    
    /**
     * Constructor that sets up the repository for Board entities.
     */
    public BoardRepository() {
        super(Board.class);
    }

    /**
     * Finds a Board entity with all its associated entities (tiles and cells).
     * Uses a custom JPQL query to fetch the board with its tiles and cells in a single query.
     *
     * @param id the ID of the board to find
     * @return an Optional containing the found Board instance with all its associations, or empty if not found
     */
    @Override
    public Optional<Board> findById(Integer id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String jpql = "SELECT b FROM Board b " +
                         "LEFT JOIN FETCH b.tiles t " +
                         "LEFT JOIN FETCH t.cell " +
                         "WHERE b.id = :id";
            TypedQuery<Board> query = em.createQuery(jpql, Board.class);
            query.setParameter("id", id);
            return Optional.ofNullable(query.getSingleResult());
        } catch (Exception e) {
            return Optional.empty();
        } finally {
            em.close();
        }
    }
} 