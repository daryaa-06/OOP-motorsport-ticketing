package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import model.*;

import java.awt.*;

public class CosPanel extends JPanel {
    // biletele afisate in lista
    private DefaultListModel<Bilet>listaModel=new DefaultListModel<>();
    private JList <Bilet> listaBilete=new JList<>(listaModel);

    private JCheckBox student=new JCheckBox("Sunt student");
    private JLabel reducereStudent=new JLabel("");
    private JLabel reducereGrup=new JLabel("");
    private JLabel subtotal=new JLabel("Subtotal: 0 €");
    private JLabel total=new JLabel("Total: 0 €");
    private JButton elimina=new JButton("Elimina");
    private JButton plateste=new JButton("Plateste");


    public CosPanel(){
        setLayout(new BorderLayout(10,10));
        setBorder(new EmptyBorder(15,15,15,15));

        // lista de bilete
        listaBilete.setFont(new Font("Bahnschrift", Font.PLAIN,22));
        listaBilete.setFixedCellHeight(50);
        listaBilete.setBorder(new EmptyBorder(10,10,10,10));
        add(listaBilete,BorderLayout.CENTER);

        Font textFont=new Font("Bahnschrift",Font.PLAIN,20);
        student.setFont(textFont);
        reducereStudent.setFont(textFont);
        reducereGrup.setFont(textFont);
        elimina.setFont(textFont);
        plateste.setFont(textFont);
        subtotal.setFont(textFont);

        // detaliile reducerilor
        JPanel jos=new JPanel(new GridLayout(0,1,5,5));
        jos.add(student);
        jos.add(reducereStudent);
        jos.add(reducereGrup);
        jos.add(subtotal);
        total.setFont(new Font("Bahnschrift",Font.BOLD,26));
        jos.add(total);

        // butoane de plata si eliminare bilet
        JPanel butoane=new JPanel(new FlowLayout(FlowLayout.LEFT));
        butoane.add(elimina);
        butoane.add(plateste);
        jos.add(butoane);

        add(jos,BorderLayout.SOUTH);
    }
    public DefaultListModel<Bilet> getListaModel(){
        return listaModel;
    }
    public JList<Bilet> getListaBilete(){
        return listaBilete;
    }
    public JCheckBox getStudent(){
        return student;
    }

    public JLabel getReducereGrup() {
        return reducereGrup;
    }
    public JLabel getReducereStudent(){
        return reducereStudent;
    }
    public JLabel getSubtotal() {
        return subtotal;
    }
    public JLabel getTotal(){
        return total;
    }
    public JButton getElimina(){
        return elimina;
    }
    public JButton getPlateste(){
        return plateste;
    }
}
