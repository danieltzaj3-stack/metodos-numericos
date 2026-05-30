package com.metodos.metodos;

public class Biseccion {

    public static double calcular(double a, double b) {

        double c = 0;

        for(int i = 0; i < 30; i++) {

            c = (a + b) / 2;

            if((c * c - 4) == 0)
                break;

            if((a * a - 4) * (c * c - 4) < 0)
                b = c;
            else
                a = c;
        }

        return c;
    }
}
