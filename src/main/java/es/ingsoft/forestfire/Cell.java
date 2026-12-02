package es.ingsoft.forestfire;

public class Cell {

    static final double PBURN = 0.00006;
    static final double PGROWTH = 0.01;

    private final Chance chance;
    private State state = State.EMPTY;

    public Cell() {
        this(new RandomChance());
    }

    Cell(Chance chance) {
        this.chance = chance;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasBurningNeighbour) {
        switch (state) {
            case BURNING -> state = State.EMPTY;
            case TREE -> {
                if (hasBurningNeighbour || chance.occurs(PBURN)) {
                    state = State.BURNING;
                }
            }
            case EMPTY -> {
                if (chance.occurs(PGROWTH)) {
                    state = State.TREE;
                }
            }
        }
    }
}
