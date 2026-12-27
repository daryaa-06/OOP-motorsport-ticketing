package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Cursa {
    private String nume;
    private String tara;
    private LocalDate data;
    private LinkedHashMap<String, Tribuna> tribune=new LinkedHashMap<>();

    public Cursa(String nume, String tara, LocalDate data) {
        this.nume = nume;
        this.tara = tara;
        this.data = data;
    }
    public String getNume(){
        return nume;
    }
    public String getTara(){
        return tara;
    }
    public LocalDate getData(){
        return data;
    }
    public LinkedHashMap<String,Tribuna> getTribune(){
        return tribune;
    }
    // A: adauga tribuna in map, cu numele ei ca si cheie
    public void adaugaTribuna(Tribuna t){

    }
    //A: alt constructor(overloading). Primeste in plus si o lista de tribune.
    //A: toString()
}
