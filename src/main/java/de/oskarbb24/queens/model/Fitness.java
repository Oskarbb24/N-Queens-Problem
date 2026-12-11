package de.oskarbb24.queens.model;

public class Fitness {

    public static int countCollisions(Individual individual) {
        int collisions = 0;
        int[] cols = individual.getColumns();

        for (int j=0; j<cols.length; j++) {
            for (int i=j+1; i<cols.length; i++) {
                if ((cols[j] == cols[i]) || (Math.abs(i-j) == Math.abs(cols[j]-cols[i]))) {
                    collisions ++;
                }
            }
        }

        return collisions;
    }

    public static int calculateFitness(Individual individual) {
        int collisions = countCollisions(individual);
        int n = individual.getColumns().length;
        int m = (n * (n-1)) / 2;
        return m - collisions;

    }




}
