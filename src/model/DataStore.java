package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class DataStore {
    private ArrayList<Cursa> curse=new ArrayList<>();
    private ArrayList<Comanda> comenzi=new ArrayList<>();
    private Client clientActual=new Client("Client1",true);

    public ArrayList<Cursa> getCurse(){
        return curse;
    }
    public ArrayList<Comanda>getComenzi(){
        return comenzi;
    }
    public Client getClientActual(){
        return clientActual;
    }
    public void adaugaComanda(Comanda c){
        comenzi.add(c);
    }
    // A: 6 curse reale, fiecare cu 3 tribune noi si cateva locuri deja ocupate(la o tribuna peste 80%)
    public void dateTest(){

    }
    // A: returneaza cursele din tara selectata

    public ArrayList<Cursa> filtreazaCurse(String tara){
        return new ArrayList<>();
    }
    // A: returneaza cursele din intervalul de date selectat + exceptie daca intervalul nu se potriveste

    public ArrayList<Cursa> filtreazaCurse(LocalDate start, LocalDate sfarsit) throws ExceptieDateInvalide{
        return new ArrayList<>();
    }
    //A: sorteaza cursele dupa data, apoi dupa nume
    public void sorteazaCurse(){

    }
}
