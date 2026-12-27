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
    //A: returneaza eticheta locului(rand coloana), de ex A10
    @Override
    public String toString(){
        return "";
    }
    //A: scrie equals() si hashCode()-dupa rand si coloana
}
