package com.metodos.metodos;

public class NewtonRaphson {

    private static double f(double x) {
        return x * x - 4; // f(x) = x² - 4
    }

    private static double df(double x) {
        return 2 * x; // f'(x) = 2x
    }

    public static double calcular(double x0) {
        double x = x0;

        for (int i = 0; i < 100; i++) {
            double fx  = f(x);
            double dfx = df(x);

            if (Math.abs(dfx) < 1e-10) break;

            double xNuevo = x - fx / dfx;

            if (Math.abs(xNuevo - x) < 1e-7) {
                x = xNuevo;
                break;
            }
            x = xNuevo;
        }

        return x;
    }
}