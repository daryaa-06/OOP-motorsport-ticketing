package controller;

import model.*;
import view.ModificaDialog;
import javax.swing.*;
import java.awt.Window;


public class ModificaController {
    private Bilet bilet;
    private ModificaDialog dialog;
    private Cos cos;
    private BileteleMeleController bilete;

    public ModificaController(Window parinte, Bilet b, Cos cos, BileteleMeleController bilete) {
        this.bilete = bilete;
        this.bilet = b;
        this.cos = cos;
        boolean oZi = !b.getTip().equals("Weekend");
        dialog = new ModificaDialog(parinte,"Modifică bilet • " + b.getCursa(),oZi);
        for(Tribuna t : b.getCursa().getTribune().values()){
            dialog.getTribune().addItem(t);
        }
        dialog.getTribune().setSelectedItem(b.getTribuna());
        if(b.getTip().equals("Sambata")) dialog.getZile().setSelectedIndex(1);
        if(b.getTip().equals("Duminica")) dialog.getZile().setSelectedIndex(2);

        dialog.getTribune().addActionListener(e -> incarcaLocuri());
        dialog.getLocuri().addActionListener(e -> actualizeaza());
        dialog.getZile().addActionListener(e -> actualizeaza());
        dialog.getConfirma().addActionListener(e -> confirma());
        incarcaLocuri();
        dialog.setVisible(true);
    }

    private void confirma(){
        try {
            modifica(bilet,tribuna(),loc(),tip());
            bilete.refresh();
            dialog.dispose();
        } catch(ExceptieLocIndisponibil e){
            JOptionPane.showMessageDialog(dialog,e.getMessage());
            incarcaLocuri();
        }
    }

    private Tribuna tribuna(){
        return (Tribuna) dialog.getTribune().getSelectedItem();
    }

    private Loc loc(){
        return (Loc) dialog.getLocuri().getSelectedItem();
    }

    private String tip() {
        if(bilet.getTip().equals("Weekend")) return "Weekend";
        if(dialog.getZile().getSelectedIndex()==0) return "Vineri";
        if(dialog.getZile().getSelectedIndex()==1) return "Sambata";
        return "Duminica";
    }

    private void incarcaLocuri(){
        Tribuna t = tribuna();
        dialog.getLocuri().removeAllItems();
        if(t==bilet.getTribuna())
            dialog.getLocuri().addItem(bilet.getLoc());
        for(Loc l : t.getLocuriLibere()){
            if(!t.inCos(l,cos))
                dialog.getLocuri().addItem(l);
        }
        actualizeaza();
    }

    private void actualizeaza(){
        dialog.getConfirma().setEnabled(false);
        if(loc()==null){
            dialog.getPret().setText("Fără locuri");
            return;
        }
        try {
            double suma;
            if(tip().equals("Weekend"))
                suma = CalculatorPret.pretWeekend(tribuna());
            else
                suma = CalculatorPret.pretCurent(tribuna(),tip());
            dialog.getPret().setText(String.format("%.2f €",suma));
            dialog.getConfirma().setEnabled(true);
        } catch(ExceptieDateInvalide e){
            dialog.getPret().setText(e.getMessage());
        }
    }

    public static void modifica(Bilet b, Tribuna t, Loc l, String tip) throws ExceptieLocIndisponibil {
        if (t != b.getTribuna() || !l.equals(b.getLoc())) {
            // Rezervăm locul nou înainte să-l eliberăm pe cel vechi.
            t.ocupaLoc(l);
            b.getTribuna().elibereazaLoc(b.getLoc());
        }
        if(b.getTip().equals("Weekend")) b.modificaBilet(t,l);
        else ((BiletOZi)b).modificaBilet(t,l,tip);
    }
}
