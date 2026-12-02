package es.ingsoft.forestfire;

import java.util.ArrayList;
import java.util.List;

class SpyChance implements Chance {

    private boolean answer;
    final List<Double> askedProbabilities = new ArrayList<>();

    SpyChance(boolean answer) {
        this.answer = answer;
    }

    void reset(boolean answer) {
        this.answer = answer;
        askedProbabilities.clear();
    }

    @Override
    public boolean occurs(double probability) {
        askedProbabilities.add(probability);
        return answer;
    }
}
