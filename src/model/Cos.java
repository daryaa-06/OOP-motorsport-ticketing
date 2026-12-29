package model;

import java.util.ArrayList;

public class Cos {
    private ArrayList<Bilet> bilete=new ArrayList<>();

    public ArrayList<Bilet> getBilete(){
        return bilete;
    }
    public void adaugaBilet(Bilet b) throws  ExceptieLocIndisponibil{
        //poate fi adaugat doar daca e liber si nu e selectat deja
        if(b.getLoc().isOcupat())
            throw new ExceptieLocIndisponibil("Locul "+b.getLoc()+" din tribuna "+b.getTribuna()+" este deja ocupat!");
        for(Bilet rezervat: bilete){
            if(rezervat.getCursa()==b.getCursa() && rezervat.getTribuna()==b.getTribuna() && rezervat.getLoc()==b.getLoc()){
                throw new ExceptieLocIndisponibil("Locul "+b.getLoc()+" din tribuna "+b.getTribuna()+" este deja in cos!");
            }
        }
        bilete.add(b);
    }

    public void adaugaBilet(ArrayList<Bilet> listaBilete) throws  ExceptieLocIndisponibil{
        for(Bilet b: listaBilete){
            adaugaBilet(b);
        }
    }
    public void eliminaBilet(Bilet b){
        bilete.remove(b);
    }
    public void golesteCos(){
        bilete.clear();
    }
    public double calculeazaSubtotal()throws ExceptieDateInvalide{
        double sum=0;
        for(Bilet b: bilete){
            sum+=b.pretBilet();
        }
        return sum;
    }
    public double calculeazaTotal(ArrayList<Reducere> reduceri) throws ExceptieDateInvalide{
        // subtotal - reducerile valabile pentru acest cos(reducerile se cumuleaza)
        double total= calculeazaSubtotal();
        for(Reducere r: reduceri){
            if(r.seAplica(this))
                total-=r.calculeazaReducere(this);
        }
        return total;
    }
    public int numarBilete(){
        return getBilete().size();
    }

    public void verifCos() throws ExceptieDateInvalide{
        if(numarBilete()==0)
            throw new ExceptieDateInvalide("Cosul de cumparaturi este gol! Adauga bilete pentru a putea plati.");
    }
}
