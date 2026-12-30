package model;

public class BiletOZi extends Bilet{
    private String zi;
    public BiletOZi(Cursa cursa,Tribuna tribuna, Loc loc, Client client,String zi){
        super(cursa,tribuna,loc,client);
        this.zi=zi;
    }
    public String getZi(){
        return zi;
    }
    @Override
    public double pretBilet() throws  ExceptieDateInvalide{
            return CalculatorPret.pretCurent(getTribuna(),this.zi);
    }
    public void modificaBilet(Tribuna tribuna, Loc loc,String zi){
        modificaBilet(tribuna,loc);
        this.zi=zi;
    }
    @Override
    public String toString() {
        return "Datele biletului pentru o zi: " + "#" + getId() + " Cursa: " + getCursa() + " Tribuna: " + getTribuna() + " Loc: " + getLoc()
                + " ziua: " + getZi();
    }
    public String getTip(){
        return this.zi;
    }
}
