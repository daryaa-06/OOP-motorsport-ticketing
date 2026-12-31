package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Comanda {
    private static int contor=1;
    private int idComanda;
    private Client client;
    private ArrayList<Bilet> bilete;
    private LocalDateTime data;
    private double total;

    public Comanda(Client client,ArrayList<Bilet> bilete,double total){
        this.client=client;
        this.bilete=new ArrayList<>(bilete);
        this.total=total;
        this.idComanda=contor;
        contor++;
        this.data=LocalDateTime.now();
    }

    //data formatata
    public String getDataFormatata(){
        return data.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }
    public int getId(){
        return this.idComanda;
    }
    public Client getClient(){
        return this.client;
    }
    public ArrayList<Bilet> getBilete(){
        return this.bilete;
    }
    public LocalDateTime getData(){
        return this.data;
    }
    public double getTotal() {
        return total;
    }

    @Override
    public String toString(){
        return "Comanda ID: "+idComanda+", data: "+ getDataFormatata()+", numar de bilete: "+bilete.size()+", total: "+String.format("%.2f",total)+" €";
    }
}
