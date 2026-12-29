package model;

import java.util.ArrayList;

public class RecomandareLocuri {
    // Locurile sunt generate în ordinea rândurilor și a coloanelor.
    public static ArrayList<Loc> cauta(Tribuna t, int numar) {
        ArrayList<Loc> rezultat = new ArrayList<>();
        if (numar < 1 || numar > t.getColoane()) return rezultat;
        double minim = Double.POSITIVE_INFINITY;
        ArrayList<Loc> locuri = t.getLocuri();
        double centruX = (t.getColoane() + 1) / 2.0;
        double centruY = (t.getRanduri() + 1) / 2.0;
        int consecutive = 0;
        for (int i = 0; i < locuri.size(); i++) {
            Loc loc = locuri.get(i);
            if (loc.getColoana() == 1) consecutive = 0;
            if (loc.isOcupat()) {
                consecutive = 0;
                continue;
            }
            consecutive++;
            if (consecutive < numar) continue;
            // Comparăm mijlocul grupului cu centrul tribunei.
            double x = loc.getColoana() - (numar - 1) / 2.0;
            double y = loc.getRand() - 'A' + 1;
            double distanta = Math.hypot(x - centruX, y - centruY);
            if (distanta < minim) {
                minim = distanta;
                rezultat.clear();
                for (int j = i - numar + 1; j <= i; j++) {
                    rezultat.add(locuri.get(j));
                }
            }
        }
        return rezultat;
    }
}
