package de.oskarbb24.queens.operators.crossover;

import de.oskarbb24.queens.model.Individual;

import java.util.Random;


public class OnePointCrossover implements Crossover {

    public final Random random;

    public OnePointCrossover(Random random) {
        this.random = random;
    }

    @Override
    public void crossover(Individual T, Individual S) {
        int n = T.getColumns().length;
        int t = random.nextInt(n-1) + 1;

        int[] colsT = T.getColumns();
        int[] colsS = S.getColumns();

        for (int i=t; i<n; i++) {
            int tmp = colsT[i];
            colsT[i] = colsS[i];
            colsS[i] = tmp;

        }
    }

}
