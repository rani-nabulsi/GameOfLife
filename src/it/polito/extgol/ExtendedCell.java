package it.polito.extgol;

public abstract class ExtendedCell extends Cell {
    protected int survivalBonus = 0;
    
    public ExtendedCell() {
        super();
        this.lifepoints = 0;
    }

    protected abstract boolean shouldSurvive(int liveNeighbors);

    @Override
    public Boolean evolve(int liveNeighbors) {
        if (!isAlive()) {
            if (liveNeighbors == 3) {
                setAlive(true);
                setLifePoints(0);
                return true;
            }
            return false;
        }

        boolean survives = shouldSurvive(liveNeighbors);

        if (survives) {
            lifepoints++; 
        } else {
            lifepoints--;
        }

        boolean stillAlive = survives && lifepoints > 0;
        setAlive(stillAlive);

        return stillAlive;
    }
}