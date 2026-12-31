package view;

import javax.swing.*;
import java.awt.*;

public class Tema {
    public static final Color FUNDAL = new Color(16,18,23);
    public static final Color PANOU = new Color(27,31,40);
    public static final Color CAMP = new Color(53,61,79);
    public static final Color ROSU = new Color(181,23,49);

    public static JPanel panou(LayoutManager layout){
        JPanel p = new JPanel(layout);
        p.setBackground(PANOU);
        return p;
    }

    public static JLabel eticheta(String text){
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        return label;
    }

    public static void buton(JButton b,Color culoare){
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setBackground(culoare);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif",Font.BOLD,14));
        b.setBorder(BorderFactory.createEmptyBorder(8,14,8,14));
    }
}
