package view;

import javax.swing.*;
import java.awt.*;

public class Tema {
    public static final Color FUNDAL = new Color(0x101217);
    public static final Color CARD = new Color(0x1B1F28);
    public static final Color TEXT = new Color(0xF5F6FA);
    public static final Color ACCENT = new Color(0xE72B43);

    public static void aplica() throws UnsupportedLookAndFeelException {
        UIManager.setLookAndFeel(new javax.swing.plaf.nimbus.NimbusLookAndFeel());
        UIManager.put("control", CARD);
        UIManager.put("nimbusBase", new Color(0x303644));
        UIManager.put("nimbusLightBackground", CARD);
        UIManager.put("nimbusSelectionBackground", new Color(0x962339));
        UIManager.put("nimbusSelectedText", TEXT);
        UIManager.put("nimbusDisabledText", new Color(0x9FA5B5));
        UIManager.put("nimbusFocus", ACCENT);
        UIManager.put("text", TEXT);
        UIManager.put("defaultFont", new Font("SansSerif", Font.PLAIN, 14));
        UIManager.put("Table.alternateRowColor", new Color(0x232833));
        UIManager.put("ToolTip.background", TEXT);
        UIManager.put("ToolTip.foreground", FUNDAL);
    }

    public static JButton actiune(String text, Color fundal) {
        JButton b = buton(text);
        b.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        b.addPropertyChangeListener("enabled", e -> {
            b.setBackground(b.isEnabled() ? fundal : new Color(0x343944));
            b.setForeground(b.isEnabled() ? Color.WHITE : new Color(0xCFD5DF));
            b.setCursor(Cursor.getPredefinedCursor(b.isEnabled() ? Cursor.HAND_CURSOR : Cursor.DEFAULT_CURSOR));
        });
        b.setBackground(fundal);
        b.setForeground(Color.WHITE);
        return b;
    }

    public static JButton buton(String text) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color fond = getBackground();
                if (getModel().isRollover() && isEnabled()) fond = Color.WHITE.equals(getForeground()) ? fond.darker() : fond.brighter();
                g2.setColor(fond);
                g2.fillRoundRect(1, 1, getWidth()-2, getHeight()-2, 14, 14);
                if (isFocusOwner()) {
                    g2.setColor(Color.WHITE);
                    g2.drawRoundRect(2, 2, getWidth()-5, getHeight()-5, 14, 14);
                }
                g2.setColor(getForeground());
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth()-fm.stringWidth(getText()))/2,
                        (getHeight()-fm.getHeight())/2 + fm.getAscent());
                g2.dispose();
            }
        };
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setBackground(ACCENT);
        b.setForeground(TEXT);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}
