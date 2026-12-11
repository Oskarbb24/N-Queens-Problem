package de.oskarbb24.queens.operators.mutation;

import de.oskarbb24.queens.model.Individual;

import java.util.Random;

public class FlipMutation implements Mutation {

    public final Random random;

    public FlipMutation(Random random) {
        this.random = random;
    }

    @Override
    public void mutation(Individual individual) {
        int n = individual.getColumns().length;
        double w = 1.0 / n;

        for (int k=0; k<n; k++) {
            double zz = random.nextDouble();
            if (zz < w) {
                int r = random.nextInt(n - 1);
                if (r >= individual.getColumns()[k]) {
                    r++;
                }

                individual.getColumns()[k] = r;
            }
        }


    }

}
