package model;

public class BiletWeekend extends Bilet{
    public BiletWeekend(Cursa cursa, Tribuna tribuna, Loc loc, Client client){
        super(cursa,tribuna,loc,client);
    }
    @Override
    public double pretBilet() throws  ExceptieDateInvalide{
        return CalculatorPret.pretWeekend(getTribuna());
    }
    @Override
    public String toString() {
        return "Datele biletului pentru tot weekend-ul de cursa: " + "#" + getId() + " Cursa: " + getCursa() +
                " Tribuna: " + getTribuna() + " Loc: " + getLoc();
    }
    @Override
    public String getTip(){
        return "Weekend";
    }
}
