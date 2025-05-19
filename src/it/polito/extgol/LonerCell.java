package it.polito.extgol;


public class LonerCell extends ExtendedCell {
    
    public LonerCell() {
        super();
        setType(CellType.LONER);
    }

    
    @Override
    protected boolean shouldSurvive(int neighbors) {
        // Can survive with 1-3 neighbors
        return neighbors >= 1 && neighbors <= 3;
    }
}