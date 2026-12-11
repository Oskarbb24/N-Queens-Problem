package de.oskarbb24.queens.algorithm;

import de.oskarbb24.queens.model.*;
import de.oskarbb24.queens.operators.crossover.Crossover;
import de.oskarbb24.queens.operators.mutation.Mutation;
import de.oskarbb24.queens.operators.replacement.Replacement;
import de.oskarbb24.queens.operators.selection.Selection;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import static de.oskarbb24.queens.model.Fitness.calculateFitness;

public class GeneticAlgorithm {

    private int n;
    private int p;
    private int maxit;
    private Random random;
    private Selection selection;
    private Crossover crossover;
    private Mutation mutation;
    private Replacement replacement;

    public GeneticAlgorithm(int n, int p, int maxit, Crossover crossover, Random random, Selection selection, Mutation mutation, Replacement replacement) {
        this.n = n;
        this.p = p;
        this.maxit = maxit;
        this.crossover = crossover;
        this.random = random;
        this.selection = selection;
        this.mutation = mutation;
        this.replacement = replacement;
    }

    public Individual runGeneticAlgorithm() {
        List<Individual> population = new ArrayList<>();

        for (int i=0; i<this.p; i++) {
            population.add(new Individual(this.n, this.random));
        }

        Individual bestIndividual = new Individual(findBest(population));

        int maxFitness = n * (n - 1) / 2;

        for (int i=0; i<this.maxit; i++) {
            List<Individual> children = new ArrayList<>();

            for (int j=0; j<(p/2); j++) {
                Individual mother = selection.select(population);
                Individual father = selection.select(population);
                Individual daughter = new Individual(mother);
                Individual son = new Individual(father);
                crossover.crossover(daughter, son);
                mutation.mutation(daughter);
                mutation.mutation(son);
                children.add(daughter);
                children.add(son);
            }

            population = replacement.replace(population, children);

            Individual currentbest = findBest(population);

            if (calculateFitness(currentbest) > calculateFitness(bestIndividual)) {
                bestIndividual = new Individual(currentbest);
            }

            if (calculateFitness(bestIndividual) == maxFitness) {
                break;
            }

        }

        return bestIndividual;
    }


    private static Individual findBest(List<Individual> population) {
        Individual bestIndividual = population.getFirst();
        int bestFitness = calculateFitness(bestIndividual);

        for (int i=1; i< population.size(); i++) {
            Individual current = population.get(i);
            int currentFitness = calculateFitness(current);

            if (currentFitness > bestFitness) {
                bestFitness = currentFitness;
                bestIndividual = current;
            }
        }

        return bestIndividual;
    }

}
