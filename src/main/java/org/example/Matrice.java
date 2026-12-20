
package org.example;

import java.util.Random;

public class Matrice {

    public static int[][] genererMatrice(int M, int N, int A, int B) {

        if (M <= 0 || N <= 0 || A > B) {
            throw new IllegalArgumentException("Parametres invalides");
        }

        int[][] matrice = new int[M][N];
        Random random = new Random();

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                matrice[i][j] = random.nextInt(B - A + 1) + A;
            }
        }

        return matrice;
    }
}
