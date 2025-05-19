package it.polito.extgol;

public class SocialCell extends ExtendedCell {
    
    public SocialCell() {
        super();
        setType(CellType.SOCIAL);
    }

    @Override
    protected boolean shouldSurvive(int neighbors) {
        // Can survive with 2-8 neighbors
        return neighbors >= 2 && neighbors <= 8;
    }
}
