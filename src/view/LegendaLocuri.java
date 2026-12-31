package view;

import javax.swing.*;
import java.awt.*;

public class LegendaLocuri extends JPanel {
    public static final Color LIBER = new Color(151,225,182);
    public static final Color OCUPAT = new Color(158,23,48);
    public static final Color IN_COS = new Color(145,198,255);
    public static final Color SELECTAT = new Color(255,209,94);

    public static JPanel creeazaLegenda(){
        return new LegendaLocuri();
    }

    public LegendaLocuri(){
        setBackground(Tema.PANOU);
        adauga("Liber",LIBER);
        adauga("În coș",IN_COS);
        adauga("Ocupat",OCUPAT);
        adauga("Selectat",SELECTAT);
    }

    private void adauga(String text,Color culoare){
        JLabel eticheta = new JLabel("  " + text + "  ");
        eticheta.setOpaque(true);
        if(culoare.equals(OCUPAT)) eticheta.setForeground(Color.WHITE);
        else eticheta.setForeground(Color.BLACK);
        eticheta.setBackground(culoare);
        add(eticheta);
    }
}
