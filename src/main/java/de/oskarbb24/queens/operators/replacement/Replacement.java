package de.oskarbb24.queens.operators.replacement;

import de.oskarbb24.queens.model.Individual;

import java.util.List;

public interface Replacement {

    public List<Individual> replace(List<Individual> population, List<Individual> children);
}
