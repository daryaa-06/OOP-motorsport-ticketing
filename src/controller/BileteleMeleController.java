package controller;

import model.Bilet;
import model.Comanda;
import model.DataStore;
import view.BileteleMelePanel;

import javax.swing.*;

public class BileteleMeleController {
    private BileteleMelePanel panelBilete;
    private DataStore date;

    public BileteleMeleController(BileteleMelePanel panelBilete,DataStore date){
        this.panelBilete=panelBilete;
        this.date=date;

        panelBilete.getReturneaza().addActionListener(e->returneazaBilet());
    }

    //elibereaza locul si il scoate din comanda
    private void returneazaBilet(){
        Bilet b=panelBilete.getListaBilete().getSelectedValue();
        if(b==null){
            JOptionPane.showMessageDialog(panelBilete,"Nu e selectat un bilet!");
            return ;
        }
        int decizie=JOptionPane.showConfirmDialog(panelBilete,
                "Ești sigur că vrei să retrnezi biletul?\n"+b, "Retrnare bilet",JOptionPane.YES_NO_OPTION);
        if(decizie!=JOptionPane.YES_OPTION)
            return;

        b.getTribuna().elibereazaLoc(b.getLoc());
        for(Comanda c: date.getComenzi())
            c.getBilete().remove(b);

        refresh();
        JOptionPane.showMessageDialog(panelBilete,"Biletul a fost returnat cu succes!");
    }


    public void refresh(){
        panelBilete.getListaModel().clear();
        //parcurg tot istoricul de comenzi
        for(Comanda c: date.getComenzi())
            // pentru fiecare comanda, trec prin biletele comenzii curente
            for(Bilet b: c.getBilete())
                panelBilete.getListaModel().addElement(b);
    }
}
