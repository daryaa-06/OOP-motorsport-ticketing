package view;

import javax.swing.*;
import java.awt.GridLayout;

public class Preferinte {
    private JCheckBox start = new JCheckBox("Vedere la start");
    private JCheckBox depasiri = new JCheckBox("Zonă de depășiri");
    private JCheckBox acoperita = new JCheckBox("Tribună acoperită");

    public boolean deschide(JPanel parinte, String cursa, String perioada, double buget){
        JPanel p = Tema.panou(new GridLayout(6,1,0,6));
        p.setBorder(BorderFactory.createEmptyBorder(14,18,14,18));
        p.add(Tema.eticheta(cursa + "  /  " + perioada));
        for(JCheckBox optiune : new JCheckBox[]{start,depasiri,acoperita}){
            optiune.setBackground(Tema.PANOU);
            optiune.setForeground(java.awt.Color.WHITE);
        }
        p.add(start);
        p.add(depasiri);
        p.add(acoperita);
        if(buget==0) p.add(Tema.eticheta("Buget nelimitat"));
        else p.add(Tema.eticheta("Maxim " + Math.round(buget*100)/100.0 + " € pe bilet"));
        p.add(Tema.eticheta("Fără preferințe sau la egalitate alegem prețul cel mai mic."));
        int raspuns = JOptionPane.showConfirmDialog(parinte,p,"Recomandare de tribună",JOptionPane.OK_CANCEL_OPTION);
        return raspuns==JOptionPane.OK_OPTION;
    }

    public boolean isStart(){ return start.isSelected(); }
    public boolean isDepasiri(){ return depasiri.isSelected(); }
    public boolean isAcoperita(){ return acoperita.isSelected(); }
}
