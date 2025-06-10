package it.polito.extgol;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("LONER")
public class LonerCell extends Cell {
    
    public LonerCell() {
        super();
        this.type = CellType.LONER;
    }

    public LonerCell(Coord tileCoord) {
        super(tileCoord);
        this.type = CellType.LONER;
    }

    public LonerCell(Coord tileCoord, Tile t, Board b, Game g) {
        super(tileCoord, t, b, g);
        this.type = CellType.LONER;
    }
    
    @Override
    public Boolean evolve(int aliveNeighbors) {
        if (!isAlive()) {
            boolean willRespawn = aliveNeighbors == 3;
            if (willRespawn) {
                this.lifepoints = 0;
            }
            return willRespawn;
        }
        
        boolean willLive = aliveNeighbors >= 1 && aliveNeighbors <= 3;
        
        if (!willLive) {
            this.lifepoints -= 1;
        } else {
            this.lifepoints += 1;
        }
        
        return willLive;
    }
}