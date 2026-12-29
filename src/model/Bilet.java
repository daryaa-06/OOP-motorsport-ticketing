package model;

public abstract class Bilet {
    private static int contor=1;
    private Cursa cursa;
    private Tribuna tribuna;
    private int id;
    private Loc loc;
    private Client client;

    public Bilet(Cursa cursa,Tribuna tribuna,Loc loc,Client client){
        this.cursa=cursa;
        this.tribuna=tribuna;
        this.id=contor;
        contor++;
        this.loc=loc;
        this.client=client;
    }
    public Cursa getCursa(){
        return cursa;
    }
    public Tribuna getTribuna(){
        return tribuna;
    }
    public int getId(){
        return id;
    }
    public Loc getLoc(){
        return loc;
    }
    public Client getClient(){
        return client;
    }
    public void modificaBilet(Tribuna tribuna, Loc loc){
        this.tribuna=tribuna;
        this.loc=loc;
    }
    public abstract double pretBilet() throws  ExceptieDateInvalide;
    public abstract String getTip();
}
