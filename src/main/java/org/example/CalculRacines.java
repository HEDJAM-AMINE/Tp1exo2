
package org.example;

import java.util.ArrayList;
import java.util.List;

public class CalculRacines {

    public static List<Double> calculerRacines(int A, int B) {

        if (A < 0 || A > B) {
            throw new IllegalArgumentException("Parametres invalides");
        }

        List<Double> racines = new ArrayList<>();

        for (int i = A; i <= B; i++) {
            racines.add(Math.sqrt(i));
        }

        return racines;
    }
}
