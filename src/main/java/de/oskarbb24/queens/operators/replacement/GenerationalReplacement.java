package de.oskarbb24.queens.operators.replacement;

import de.oskarbb24.queens.model.Individual;

import java.util.List;

public class GenerationalReplacement implements Replacement {

    @Override
    public List<Individual> replace(List<Individual> population, List<Individual> children) {
        return children;
    }
}
