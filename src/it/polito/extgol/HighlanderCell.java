package it.polito.extgol;


public class HighlanderCell extends ExtendedCell {
    private int graceTurns = 3;

    public HighlanderCell() {
        super();
        setType(CellType.HIGHLANDER);
    }

     @Override
    protected boolean shouldSurvive(int neighbors) {
        boolean classicalSurvival = neighbors == 2 || neighbors == 3;
        
        if (!classicalSurvival && graceTurns > 0) {
            graceTurns--;
            return true;
        }
        
        if (classicalSurvival) {
            graceTurns = 3;
        }
        
        return classicalSurvival;
    }
}
