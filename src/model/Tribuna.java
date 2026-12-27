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
        this. pretInitial= pretInitial;
        this.randuri=randuri;
        this.coloane=coloane;
        this.zonaStart=zonaStart;
        this.zonaDepasiri=zonaDepasiri;
        this.zonaAcoperita=zonaAcoperita;
        // A: genereaza locurile(randuri A,B,C... si coloane 1->coloane)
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

    //A: raportul dintre locuir ocupate si total locuri(numar in intervalul [0,1])
    public double getGradOcupare(){
        return 0;
    }

    // A: daca locul e deja ocupat, arunca exceptia ExceptieLocIndisponibil, altfel il marcheaza ca fiind ocupat
    public void OcupaLoc(Loc loc) throws  ExceptieLocIndisponibil{

    }
    //A: marcheaza locul ca fiind liber
    public void elibereazaLoc(Loc loc){

    }
    //A: returneaza doar locurile care sunt libere
    public ArrayList<Loc> getLocuriLibere(){
        return new ArrayList<>();
    }

    @Override
    public String toString() {
        return nume;
    }
}
