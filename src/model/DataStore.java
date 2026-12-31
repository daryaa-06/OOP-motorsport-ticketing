package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DataStore {
    private ArrayList<Cursa> curse=new ArrayList<>();
    private ArrayList<Comanda> comenzi=new ArrayList<>();
    private Client clientActual=new Client("Client1",true);

    public ArrayList<Cursa> getCurse(){
        return curse;
    }
    public ArrayList<Comanda>getComenzi(){
        return comenzi;
    }
    public Client getClientActual(){
        return clientActual;
    }
    public void adaugaComanda(Comanda c){
        comenzi.add(c);
    }

    public void dateTest() {
        if (!curse.isEmpty()) return;
        curse.add(new Cursa("Grand Prix of Spain", "Spania", LocalDate.of(2027, 4, 25), creeazaTribune(34,18,4)));
        curse.add(new Cursa("Grand Prix of Italy", "Italia", LocalDate.of(2027, 5, 30), creeazaTribune(28,32,12)));
        curse.add(new Cursa("Dutch TT", "Olanda", LocalDate.of(2027, 6, 27), creeazaTribune(20,24,8)));
        curse.add(new Cursa("Grand Prix of Germany", "Germania", LocalDate.of(2027, 7, 11), creeazaTribune(38,14,26)));
        curse.add(new Cursa("Grand Prix of San Marino", "Italia", LocalDate.of(2027, 9, 12), creeazaTribune(16,36,22)));
        curse.add(new Cursa("Grand Prix of Valencia", "Spania", LocalDate.of(2027, 11, 14), creeazaTribune(32,20,34)));
    }

    private ArrayList<Tribuna> creeazaTribune(int start, int viraj, int generala) {
        ArrayList<Tribuna> lista = new ArrayList<>();
        lista.add(new Tribuna("Start/Finish", 150, 5, 8, true, false, true));
        lista.add(new Tribuna("Virajul 1", 100, 5, 8, false, true, false));
        lista.add(new Tribuna("Generală", 60, 5, 8, false, false, false));
        ocupaAleator(lista.get(0), start);
        ocupaAleator(lista.get(1), viraj);
        ocupaAleator(lista.get(2), generala);
        return lista;
    }

    private void ocupaAleator(Tribuna tribuna, int numar) {
        // Amestecăm copia pentru a păstra ordinea locurilor pe hartă.
        ArrayList<Loc> libere = tribuna.getLocuriLibere();
        Collections.shuffle(libere);
        for (int i = 0; i < numar; i++) {
            libere.get(i).setOcupat(true);
        }
    }

    public ArrayList<Cursa> filtreazaCurse(String tara) {
        ArrayList<Cursa> rezultat = new ArrayList<>();
        for (Cursa c : curse) {
            if (c.getTara().equalsIgnoreCase(tara)) rezultat.add(c);
        }
        return rezultat;
    }

    public ArrayList<Cursa> filtreazaCurse(LocalDate start, LocalDate sfarsit) throws ExceptieDateInvalide {
        if (start == null || sfarsit == null || start.isAfter(sfarsit)) {
            throw new ExceptieDateInvalide("Introdu un interval valid, cu data de început înainte sau egală cu cea de final.");
        }
        ArrayList<Cursa> rezultat = new ArrayList<>();
        for (Cursa c : curse) {
            if (!c.getData().isBefore(start) && !c.getData().isAfter(sfarsit)) rezultat.add(c);
        }
        return rezultat;
    }

    public void sorteazaCurse() {
        Collections.sort(curse, new Comparator<Cursa>(){
            public int compare(Cursa a, Cursa b){
                int rezultat = a.getData().compareTo(b.getData());
                if(rezultat == 0) return a.getNume().compareTo(b.getNume());
                return rezultat;
            }
        });
    }
}
