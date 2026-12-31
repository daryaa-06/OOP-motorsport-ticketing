package controller;

import view.CosPanel;
import model.*;

import javax.swing.*;
import java.util.ArrayList;

// afiseaza biletele,calculeaza totalul, elimina si plateste
public class CosController {
    private CosPanel panelC;
    private Cos cos;
    private DataStore date;
    private ArrayList<Reducere> reduceri=new ArrayList<>();

    public CosController(CosPanel panelC, Cos cos, DataStore date){
        this.panelC=panelC;
        this.cos=cos;
        this.date=date;
        reduceri.add(new ReducereStudent(date.getClientActual())); // poz 0 in lista
        reduceri.add(new ReducereGrup()); // poz 1 in lista

        panelC.getStudent().setSelected(true);
        panelC.getStudent().addActionListener(e->{
            date.getClientActual().setStudent(panelC.getStudent().isSelected());
                refresh();
        });

        panelC.getElimina().addActionListener(e->{
            Bilet b=panelC.getListaBilete().getSelectedValue();
            if(b==null){
                JOptionPane.showMessageDialog(panelC,"Selectează un bilet din coș.");
                return;
            }
            cos.eliminaBilet(b);
            refresh();
        });

        panelC.getPlateste().addActionListener(e->plateste());
        refresh();
    }
    public void refresh(){
        panelC.getListaModel().clear();
        for(Bilet b: cos.getBilete())
            panelC.getListaModel().addElement(b);

        //reducerea de student
        if(reduceri.get(0).seAplica(cos))
            panelC.getReducereStudent().setText(reduceri.get(0).descriere());
        else
            panelC.getReducereStudent().setText("");

        // reducere >=4 bilete
        if(reduceri.get(1).seAplica(cos))
            panelC.getReducereGrup().setText(reduceri.get(1).descriere());
        else
            panelC.getReducereGrup().setText("");

        try{
            panelC.getSubtotal().setText("Subtotal: "+String.format("%.2f",cos.calculeazaSubtotal())+ "€");
            panelC.getTotal().setText("Total: "+String.format("%.2f",cos.calculeazaTotal(reduceri))+ "€");
        } catch(ExceptieDateInvalide e){
            JOptionPane.showMessageDialog(panelC, e.getMessage());
        }
    }

    //plata: verifica, ocupa locurile, salveaza comanda si goleste cosul

    private void plateste(){
        try{
            cos.verifCos();
            double total=cos.calculeazaTotal(reduceri);
            for(Bilet b: cos.getBilete())
                b.getTribuna().ocupaLoc(b.getLoc());
            Comanda comanda=new Comanda(date.getClientActual(),cos.getBilete(),total);
            date.adaugaComanda(comanda);
            cos.golesteCos();
            refresh();
            JOptionPane.showMessageDialog(panelC, "Plata a reusit!\n"+comanda);
        }catch(ExceptieDateInvalide e){
            JOptionPane.showMessageDialog(panelC,e.getMessage());
        } catch(ExceptieLocIndisponibil e){
            JOptionPane.showMessageDialog(panelC,e.getMessage());
        }
    }
}
