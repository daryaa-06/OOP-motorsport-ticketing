package model;

import java.util.ArrayList;

public class Tribuna {
    private String nume;
    private double pretInitial;
    private int randuri;
    private int coloane;
    private boolean zonaStart;
    private boolean zonaDepasiri;
    private boolean zonaAcoperita;
    private ArrayList<Loc> locuri=new ArrayList<>();

    public Tribuna(String nume,double pretInitial,int randuri,int coloane,boolean zonaStart, boolean zonaDepasiri,boolean zonaAcoperita) {
        this.nume=nume;
        this.pretInitial= pretInitial;
        this.randuri=randuri;
        this.coloane=coloane;
        this.zonaStart=zonaStart;
        this.zonaDepasiri=zonaDepasiri;
        this.zonaAcoperita=zonaAcoperita;
        for (int i = 0; i < randuri; i++) {
            char rand = (char) ('A' + i);
            for (int j = 1; j <= coloane; j++) {
                locuri.add(new Loc(rand, j));
            }
        }
    }
    public String getNume(){
        return nume;
    }

    public double getPretInitial() {
        return pretInitial;
    }
    public int getRanduri(){
        return randuri;
    }
    public int getColoane(){
        return coloane;
    }
    public boolean isZonaStart(){
        return zonaStart;
    }
    public boolean isZonaDepasiri(){
        return zonaDepasiri;
    }
    public boolean isZonaAcoperita(){
        return zonaAcoperita;
    }
    public ArrayList<Loc> getLocuri(){
        return locuri;
    }

    public double getGradOcupare() {
        int ocupate = 0;
        for (Loc loc : locuri) {
            if (loc.isOcupat()) ocupate++;
        }
        if(locuri.isEmpty()) return 0;
        return (double) ocupate / locuri.size();
    }

    private Loc cautaLoc(Loc loc) {
        int index = locuri.indexOf(loc);
        if (index < 0) throw new IllegalArgumentException("Loc inexistent în tribuna " + nume);
        return locuri.get(index);
    }

    public void ocupaLoc(Loc loc) throws ExceptieLocIndisponibil {
        Loc scaun = cautaLoc(loc);
        if (scaun.isOcupat()) {
            throw new ExceptieLocIndisponibil("Locul " + scaun + " din tribuna " + nume + " este deja ocupat.");
        }
        scaun.setOcupat(true);
    }

    public void elibereazaLoc(Loc loc) {
        cautaLoc(loc).setOcupat(false);
    }

    public ArrayList<Loc> getLocuriLibere() {
        ArrayList<Loc> libere = new ArrayList<>();
        for (Loc loc : locuri) {
            if (!loc.isOcupat()) libere.add(loc);
        }
        return libere;
    }

    public boolean inCos(Loc loc, Cos cos){
        for(Bilet b : cos.getBilete()){
            if(b.getTribuna()==this && b.getLoc().equals(loc)) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return nume;
    }
}
