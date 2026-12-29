package model;

public class BiletWeekend extends Bilet{
    public BiletWeekend(Cursa cursa, Tribuna tribuna, Loc loc, Client client){
        super(cursa,tribuna,loc,client);
    }
    @Override
    public double pretBilet() throws  ExceptieDateInvalide{
        // biletul pentru intreg weekend-ul va avea o reducere(20%) fata de 3 zile luate separat
        double pretTotal=CalculatorPret.pretCurent(getTribuna(),"Vineri")+
                CalculatorPret.pretCurent(getTribuna(),"Sambata")+
                CalculatorPret.pretCurent(getTribuna(),"Duminica");

        return pretTotal-0.2*pretTotal;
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
