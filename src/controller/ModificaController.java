package controller;

import model.*;
import view.ModificaDialog;
import javax.swing.*;
import java.awt.Window;
import java.util.function.DoubleConsumer;

public class ModificaController {
    private Bilet bilet;
    private ModificaDialog dialog;
    private double pretInitial;

    public ModificaController(Window parinte, Bilet b, double pretInitial, DoubleConsumer dupaModificare) {
        this.bilet = b;
        this.pretInitial = pretInitial;
        dialog = new ModificaDialog(parinte, "Modifică bilet • " + b.getCursa(), b instanceof BiletOZi);
        for (Tribuna t : b.getCursa().getTribune().values()) dialog.getTribune().addItem(t);
        dialog.getTribune().setSelectedItem(b.getTribuna());
        if (b instanceof BiletOZi) {
            for (int i = 0; i < Tarife.ZILE.length; i++) {
                if (Tarife.ZILE[i].equals(Tarife.tip(b))) {
                    dialog.getZile().setSelectedIndex(i);
                    break;
                }
            }
        }
        dialog.getTribune().addActionListener(e -> incarcaLocuri());
        dialog.getLocuri().addActionListener(e -> actualizeaza());
        dialog.getZile().addActionListener(e -> actualizeaza());
        dialog.getConfirma().addActionListener(e -> {
            try {
                double pret = oferta();
                modifica(bilet, tribuna(), loc(), tip());
                dupaModificare.accept(pret);
                dialog.dispose();
            } catch (ExceptieLocIndisponibil ex) {
                JOptionPane.showMessageDialog(dialog, ex.getMessage());
                incarcaLocuri();
            }
        });
        incarcaLocuri();
        dialog.setVisible(true);
    }

    private Tribuna tribuna() { return (Tribuna) dialog.getTribune().getSelectedItem(); }
    private Loc loc() { return (Loc) dialog.getLocuri().getSelectedItem(); }
    private String tip() {
        return bilet instanceof BiletOZi ? Tarife.ZILE[dialog.getZile().getSelectedIndex()] : "Weekend";
    }

    private void incarcaLocuri() {
        dialog.getLocuri().removeAllItems();
        if (tribuna() == bilet.getTribuna()) dialog.getLocuri().addItem(bilet.getLoc());
        for (Loc l : tribuna().getLocuriLibere()) dialog.getLocuri().addItem(l);
        actualizeaza();
    }

    private double oferta() {
        if (loc() == bilet.getLoc() && tip().equals(Tarife.tip(bilet))) return pretInitial;
        return Tarife.pret(tribuna(), tip());
    }

    private void actualizeaza() {
        dialog.getConfirma().setEnabled(loc() != null);
        dialog.getPret().setText(loc() == null ? "Fără locuri" : String.format("%.2f €", oferta()));
    }

    public static void modifica(Bilet b, Tribuna t, Loc l, String tip) throws ExceptieLocIndisponibil {
        if (t != b.getTribuna() || !l.equals(b.getLoc())) {
            t.ocupaLoc(l);
            b.getTribuna().elibereazaLoc(b.getLoc());
        }
        if (b instanceof BiletOZi zi) zi.modificaBilet(t, l, tip);
        else b.modificaBilet(t, l);
    }
}
