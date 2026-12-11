package de.oskarbb24.queens.model;

import java.util.Arrays;
import java.util.Random;

public class Individual {

    private final int[] columns;

    public Individual(int n, Random random) {
        columns = new int[n];
        for (int i=0; i<n; i++) {
            columns[i] = random.nextInt(n);
        }
    }

    public Individual(Individual i) {
        this.columns = i.columns.clone();
    }

    public int[] getColumns() {
        return columns;
    }

    @Override
    public String toString() {
        return "Individual{" +
                "columns=" + Arrays.toString(columns) +
                '}';
    }

    public int[][] toBoard() {
        int n = columns.length;
        int[][] board = new int[n][n];
        for (int i=0; i<n; i++) {
            board[i][columns[i]] = 1;
        }

        return board;
    }
}
