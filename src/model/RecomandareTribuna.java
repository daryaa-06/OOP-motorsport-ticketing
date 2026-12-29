package model;

public class RecomandareTribuna {
    private static int criteriiIndeplinite(Tribuna t,boolean vreaStart,boolean vreaDepasiri, boolean vreaAcoperita){
        int crt=0;
        if(t.isZonaAcoperita() && vreaAcoperita)
            crt++;
        if(t.isZonaDepasiri() && vreaDepasiri)
            crt++;
        if(t.isZonaStart() && vreaStart)
            crt++;
        return crt;
    }
    private static double pretTribuna(Tribuna t, String tip) throws ExceptieDateInvalide {
        if (tip.equals("Weekend"))
            return CalculatorPret.pretWeekend(t);
        else return CalculatorPret.pretCurent(t, tip);

    }
    public static Tribuna recomanda(Cursa cursa,double buget,String tip, boolean vreaStart,boolean vreaDepasiri,
                                    boolean vreaAcoperita) throws ExceptieDateInvalide{
        if(buget<=0)
            throw new ExceptieDateInvalide("Bugetul trebuie sa fie mai mare decat 0!");
        Tribuna best=null;
        // tribuna e hashmap, vreau doar tribunele, fara chei
        for(Tribuna t: cursa.getTribune().values()){
            // doar tribunele cu locuri libere si in buget
            if(!t.getLocuriLibere().isEmpty() && pretTribuna(t,tip)<=buget){
                if(best==null)
                    best=t;
                else {
                    int criteriiTribuna = criteriiIndeplinite(t, vreaStart, vreaDepasiri, vreaAcoperita);
                    int criteriiBest = criteriiIndeplinite(best, vreaStart, vreaDepasiri, vreaAcoperita);
                    //recomadare dupa nr de criterii sau, in cazuri de criterii egale, dupa pretul mai mic al tribunei
                    if (criteriiTribuna > criteriiBest ||
                            (criteriiTribuna == criteriiBest && pretTribuna(t,tip)<pretTribuna(best,tip)))
                        best=t;
                }
            }

        }
        return best;
    }
}
