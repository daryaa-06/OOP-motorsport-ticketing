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

    public void adaugaTribuna(Tribuna t) {
        tribune.put(t.getNume(), t);
    }

    public Cursa(String nume, String tara, LocalDate data, ArrayList<Tribuna> lista) {
        this(nume, tara, data);
        for (Tribuna t : lista) {
            adaugaTribuna(t);
        }
    }

    @Override
    public String toString() {
        return nume;
    }
}
