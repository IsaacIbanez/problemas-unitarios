package es.ingsoft.sir;

public class Cell {

    static final double PINFECT = 0.00006;
    static final int RECOVERP = 5;

    private final Chance chance;
    private State state = State.SUSCEPTIBLE;
    private int daysInfected = 0;

    public Cell() {
        this(new RandomChance());
    }

    Cell(Chance chance) {
        this.chance = chance;
    }

    public State getState() {
        return state;
    }

    public void step(boolean hasInfectedNeighbour) {
        switch (state) {
            case SUSCEPTIBLE -> {
                if (hasInfectedNeighbour || chance.occurs(PINFECT)) {
                    state = State.INFECTED;
                    daysInfected = 0;
                }
            }
            case INFECTED -> {
                daysInfected++;
                if (daysInfected >= RECOVERP) {
                    state = State.RECOVERED;
                }
            }
            case RECOVERED -> {
            }
        }
    }
}
