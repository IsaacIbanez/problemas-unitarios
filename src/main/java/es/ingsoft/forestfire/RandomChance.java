package es.ingsoft.forestfire;

import java.util.Random;

public class RandomChance implements Chance {

    private final Random random;

    public RandomChance() {
        this(new Random());
    }

    public RandomChance(Random random) {
        this.random = random;
    }

    @Override
    public boolean occurs(double probability) {
        return random.nextDouble() < probability;
    }
}
