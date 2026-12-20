
package org.example;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import java.util.List;
import java.util.Arrays;

import static org.junit.Assert.*;

public class CalculTest {

    @Before
    public void setUp() {
        System.out.println("\n========== DEBUT DU TEST ==========");
    }

    // Tests de CalculRacines

    @Test
    public void testCalculerRacines() {

        System.out.println("\n--- Calcul des racines carrees ---");

        List<Double> result = CalculRacines.calculerRacines(0, 4);

        for (int i = 0; i < result.size(); i++) {
            System.out.println("Racine de " + i + " = " + result.get(i));
        }

        assertEquals(5, result.size());
        assertEquals(0.0, result.get(0), 0.0001);
        assertEquals(1.0, result.get(1), 0.0001);
        assertEquals(2.0, result.get(4), 0.0001);

        System.out.println("Test des racines : REUSSI");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRacinesParametresInvalides() {

        System.out.println("\n--- Test des parametres invalides ---");

        CalculRacines.calculerRacines(-1, 5);
    }

    @Test
    public void testTempsCalculRacines() {

        System.out.println("\n--- Temps de calcul des racines ---");

        long debut = System.currentTimeMillis();

        CalculRacines.calculerRacines(0, 100000);

        long fin = System.currentTimeMillis();

        long duree = fin - debut;

        System.out.println("Temps d'execution : " + duree + " ms");

        assertTrue("Calcul trop lent", duree < 5000);
    }

    // Tests de Matrice

    @Test
    public void testGenererMatrice() {

        System.out.println("\n--- Generation de la matrice ---");

        int M = 3;
        int N = 4;

        int[][] matrice = Matrice.genererMatrice(M, N, 1, 10);

        System.out.println("Dimensions : " + M + " x " + N);
        System.out.println("Contenu de la matrice :");

        for (int i = 0; i < M; i++) {
            System.out.println(Arrays.toString(matrice[i]));
        }

        assertEquals(M, matrice.length);
        assertEquals(N, matrice[0].length);

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                assertTrue(matrice[i][j] >= 1);
                assertTrue(matrice[i][j] <= 10);
            }
        }

        System.out.println("Test de la matrice : REUSSI");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMatriceParametresInvalides() {

        System.out.println("\n--- Test des parametres invalides ---");

        Matrice.genererMatrice(0, 4, 1, 10);
    }

    @Test
    public void testTempsMatrice() {

        System.out.println("\n--- Temps de generation de la matrice ---");

        long debut = System.currentTimeMillis();

        Matrice.genererMatrice(1000, 1000, 1, 100);

        long fin = System.currentTimeMillis();

        long duree = fin - debut;

        System.out.println("Temps d'execution : " + duree + " ms");

        assertTrue("Generation trop lente", duree < 5000);
    }

    @After
    public void tearDown() {
        System.out.println("========== FIN DU TEST ==========\n");
    }
}
