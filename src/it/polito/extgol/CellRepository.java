package it.polito.extgol;

import jakarta.persistence.EntityManager;

public class CellRepository extends GenericExtGOLRepository<Cell, Long> {
    public CellRepository() {
        super(Cell.class);
    }
    
    public Cell load(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Cell cell = em.find(Cell.class, id);
            if (cell != null) {
                if (cell.tile != null) {
                    cell.tile.getCoordinates();
                }
                cell.getGenerations().size();
            }
            return cell;
        } finally {
            em.close();
        }
    }
} 
