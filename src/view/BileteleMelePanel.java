package view;

import model.Bilet;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BileteleMelePanel extends JPanel {
    private DefaultListModel<Bilet>listaModel=new DefaultListModel<>();
    private JList <Bilet> listaBilete=new JList<>(listaModel);
    private JButton returneaza=new JButton("Returnează biletul");
    private JButton modifica=new JButton("Modifică");

    public BileteleMelePanel(){
        setLayout(new BorderLayout(10,10));
        setBorder(new EmptyBorder(15,15,15,15));

        listaBilete.setFont(new Font("Bahnschrift", Font.PLAIN,22));
        listaBilete.setFixedCellHeight(50);
        listaBilete.setBorder(new EmptyBorder(10,10,10,10));
        add(listaBilete,BorderLayout.CENTER);

        JLabel titlu=new JLabel("Biletele tale");
        titlu.setFont(new Font("Bahnschrift",Font.BOLD,30));
        add(titlu,BorderLayout.NORTH);

        // fontul pentru butoane
        Font fontText= new Font("Bahnschrift",Font.PLAIN,20);
        returneaza.setFont(fontText);
        modifica.setFont(fontText);

        // asezarea butoanelor in tab
        JPanel butoane=new JPanel(new FlowLayout(FlowLayout.LEFT));
        butoane.add(returneaza);
        butoane.add(modifica);
        add(butoane,BorderLayout.SOUTH);
    }
    public DefaultListModel<Bilet> getListaModel(){
        return listaModel;
    }

    public JList<Bilet> getListaBilete() {
        return listaBilete;
    }

    public JButton getReturneaza() {
        return returneaza;
    }

    public JButton getModifica() {
        return modifica;
    }
}
