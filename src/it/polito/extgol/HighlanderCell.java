package it.polito.extgol;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("HIGHLANDER")
public class HighlanderCell extends Cell {
    private int deathResistanceCounter = 0;

    public HighlanderCell() {
        super();
        this.type = CellType.HIGHLANDER;
    }

    public HighlanderCell(Coord tileCoord) {
        super(tileCoord);
        this.type = CellType.HIGHLANDER;
    }

    public HighlanderCell(Coord tileCoord, Tile t, Board b, Game g) {
        super(tileCoord, t, b, g);
        this.type = CellType.HIGHLANDER;
    }

    @Override
    public Boolean evolve(int aliveNeighbors) {
        if (!isAlive()) {
            deathResistanceCounter = 0;
            boolean willRespawn = aliveNeighbors == 3;
            if (willRespawn) {
                this.lifepoints = 0;
            }
            return willRespawn;
        }
        
        boolean shouldDie = aliveNeighbors < 2 || aliveNeighbors > 3;
        
        if (shouldDie) {
            if (deathResistanceCounter < 3) {
                deathResistanceCounter++;
                this.lifepoints += 1;
                return true;
            }
            this.lifepoints -= 1;
            return false;
        }
        
        deathResistanceCounter = 0;
        this.lifepoints += 1;
        return true;
    }
}
