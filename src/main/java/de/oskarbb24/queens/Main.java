package de.oskarbb24.queens;

import de.oskarbb24.queens.algorithm.GeneticAlgorithm;
import de.oskarbb24.queens.model.Individual;
import de.oskarbb24.queens.operators.crossover.Crossover;
import de.oskarbb24.queens.operators.crossover.OnePointCrossover;
import de.oskarbb24.queens.operators.mutation.FlipMutation;
import de.oskarbb24.queens.operators.mutation.Mutation;
import de.oskarbb24.queens.operators.replacement.GenerationalReplacement;
import de.oskarbb24.queens.operators.replacement.Replacement;
import de.oskarbb24.queens.operators.selection.Selection;
import de.oskarbb24.queens.operators.selection.TournamentSelection;

import java.util.Random;

import static de.oskarbb24.queens.model.Fitness.calculateFitness;


public class Main {

    public static void main(String[] args) {
        int n = 8;
        int p = 200;
        int maxit = 1000;
        Random random = new Random();

        Selection selection = new TournamentSelection(random);
        Crossover crossover = new OnePointCrossover(random);
        Mutation mutation = new FlipMutation(random);
        Replacement replacement = new GenerationalReplacement();

        GeneticAlgorithm ga = new GeneticAlgorithm(n, p, maxit, crossover, random, selection, mutation, replacement);
        Individual best = ga.runGeneticAlgorithm();

        int[][] board = best.toBoard();

        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println();
        System.out.println("Fitness: " + calculateFitness(best));

    }
}