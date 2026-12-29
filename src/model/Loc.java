package model;

public class Loc {
    private char rand;
    private int coloana;
    private boolean ocupat;

    public Loc(char rand,int coloana){
        this.rand=rand;
        this.coloana=coloana;
        this.ocupat=false;
    }
    public void setOcupat(boolean ocupat) {
        this.ocupat = ocupat;
    }
    public char getRand(){
        return rand;
    }
    public int getColoana(){
        return coloana;
    }
    public boolean isOcupat(){
        return ocupat;
    }

    @Override
    public String toString() {
        return "" + rand + coloana;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Loc)) return false;
        Loc altLoc = (Loc) obj;
        return rand == altLoc.rand && coloana == altLoc.coloana;
    }

    @Override
    public int hashCode() {
        return rand * 31 + coloana;
    }
}
