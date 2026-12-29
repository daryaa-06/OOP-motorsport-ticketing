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
        curse.add(new Cursa("Grand Prix of Spain", "Spania", LocalDate.of(2027, 4, 25), creeazaTribune()));
        curse.add(new Cursa("Grand Prix of Italy", "Italia", LocalDate.of(2027, 5, 30), creeazaTribune()));
        curse.add(new Cursa("Dutch TT", "Olanda", LocalDate.of(2027, 6, 27), creeazaTribune()));
        curse.add(new Cursa("Grand Prix of Germany", "Germania", LocalDate.of(2027, 7, 11), creeazaTribune()));
        curse.add(new Cursa("Grand Prix of San Marino", "Italia", LocalDate.of(2027, 9, 12), creeazaTribune()));
        curse.add(new Cursa("Grand Prix of Valencia", "Spania", LocalDate.of(2027, 11, 14), creeazaTribune()));
    }

    private ArrayList<Tribuna> creeazaTribune() {
        ArrayList<Tribuna> lista = new ArrayList<>();
        lista.add(new Tribuna("Start/Finish", 150, 5, 8, true, false, true));
        lista.add(new Tribuna("Virajul1", 100, 5, 8, false, true, false));
        lista.add(new Tribuna("Generală", 60, 5, 8, false, false, false));
        ocupaAleator(lista.get(0), 34);
        ocupaAleator(lista.get(1), 18);
        ocupaAleator(lista.get(2), 4);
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

    public ArrayList<Cursa> cautaCurse(String tara) {
        ArrayList<Cursa> rezultat = new ArrayList<>();
        for (Cursa c : curse) {
            if (c.getTara().equalsIgnoreCase(tara)) rezultat.add(c);
        }
        return rezultat;
    }

    public ArrayList<Cursa> cautaCurse(LocalDate start, LocalDate sfarsit) throws ExceptieDateInvalide {
        if (start == null || sfarsit == null || start.isAfter(sfarsit)) {
            throw new ExceptieDateInvalide("Introdu un interval valid, cu data de început înainte sau egală cu cea de final.");
        }
        ArrayList<Cursa> rezultat = new ArrayList<>();
        for (Cursa c : curse) {
            if (!c.getData().isBefore(start) && !c.getData().isAfter(sfarsit)) rezultat.add(c);
        }
        return rezultat;
    }

    public ArrayList<Cursa> filtreazaCurse(String tara) {
        return cautaCurse(tara);
    }

    public ArrayList<Cursa> filtreazaCurse(LocalDate start, LocalDate sfarsit) throws ExceptieDateInvalide {
        return cautaCurse(start, sfarsit);
    }

    public void sorteazaCurse() {
        curse.sort(Comparator.comparing(Cursa::getData).thenComparing(Cursa::getNume));
    }
}
