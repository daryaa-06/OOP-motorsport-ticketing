package view;

import javax.swing.*;
import javax.swing.event.*;

public class MainFrame extends JFrame {
    private JTabbedPane taburi = new JTabbedPane();
    public JTabbedPane getTaburi() { return taburi; }

    public void actualizeazaCos(int numar){
        taburi.setTitleAt(1,"Coș (" + numar + ")");
    }

    public MainFrame(JPanel curse, CosPanel cos, JPanel bilete) {
        super("MotoGP Tickets");

        taburi.addTab("Curse", curse);
        taburi.addTab("Coș (0)", cos);
        taburi.addTab("Biletele mele", bilete);
        cos.getListaModel().addListDataListener(new ListDataListener(){
            public void intervalAdded(ListDataEvent e){
                actualizeazaCos(cos.getListaModel().size());
            }
            public void intervalRemoved(ListDataEvent e){
                actualizeazaCos(cos.getListaModel().size());
            }
            public void contentsChanged(ListDataEvent e){
                actualizeazaCos(cos.getListaModel().size());
            }
        });
        setContentPane(taburi);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1080, 700));
        setSize(1160, 740);
        setLocationRelativeTo(null);
    }
}
