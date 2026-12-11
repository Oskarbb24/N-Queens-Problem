package de.oskarbb24.queens.operators.selection;

import de.oskarbb24.queens.model.Individual;

import java.util.List;
import java.util.Random;

import static de.oskarbb24.queens.model.Fitness.calculateFitness;


public class TournamentSelection implements Selection{

    public final Random random;

    public TournamentSelection(Random random) {
        this.random = random;
    }

    @Override
    public Individual select(List<Individual> population) {
        int index1 = random.nextInt(population.size());
        int index2 = random.nextInt(population.size());

        while(index1 == index2) {
            index2 = random.nextInt(population.size());
        }

        int fitness1 = calculateFitness(population.get(index1));
        int fitness2 = calculateFitness(population.get(index2));

        if (fitness1 <= fitness2) {
            return population.get(index2);
        }

        else {
            return population.get(index1);
        }
    }

}
