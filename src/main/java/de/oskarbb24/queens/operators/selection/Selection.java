package de.oskarbb24.queens.operators.selection;

import de.oskarbb24.queens.model.Individual;

import java.util.List;

public interface Selection {

    public Individual select(List<Individual> population);
}
