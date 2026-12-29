package controller;

import model.*;

public class Tarife {
    public static final String[] ZILE = {"Vineri", "Sambata", "Duminica"};

    public static double pret(Tribuna t, String tip) {
        try {
            if (tip.equals("Weekend")) {
                double suma = 0;
                for (String zi : ZILE) suma += CalculatorPret.pretCurent(t, zi);
                return suma * 0.8;
            }
            return CalculatorPret.pretCurent(t, tip);
        } catch (ExceptieDateInvalide e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }

    public static String tip(Bilet b) {
        return b instanceof BiletOZi zi ? zi.getZi() : "Weekend";
    }
}
