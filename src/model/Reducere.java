package model;

public interface Reducere {

    //verif daca reducerea e valabila pentru datele din cos
    public boolean seAplica(Cos cos);

    // returneaza valoarea reducerii(cat se scade)
    public double calculeazaReducere(Cos cos) throws ExceptieDateInvalide;

    //reducerea aplicata
    public String descriere();
}
