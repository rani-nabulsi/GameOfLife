package it.polito.extgol;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SOCIAL")
public class SocialCell extends Cell {
    public SocialCell() {
        super();
        this.type = CellType.SOCIAL;
    }

    public SocialCell(Coord tileCoord) {
        super(tileCoord);
        this.type = CellType.SOCIAL;
    }

    public SocialCell(Coord tileCoord, Tile t, Board b, Game g) {
        super(tileCoord, t, b, g);
        this.type = CellType.SOCIAL;
    }

    @Override
    public Boolean evolve(int aliveNeighbors) {
        if (!isAlive()) {
            boolean willRespawn = aliveNeighbors == 3;
            if (willRespawn) {
                setLifePoints(0);
            }
            return willRespawn;
        }
        
        boolean willLive = aliveNeighbors >= 2 && aliveNeighbors <= 8;
        
        if (!willLive) {
            setLifePoints(this.lifepoints - 1);
        } else {
            setLifePoints(this.lifepoints + 1);
        }
        
        return willLive;
    }
}
