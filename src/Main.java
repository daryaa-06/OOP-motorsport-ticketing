import controller.*;
import model.*;
import view.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
        SwingUtilities.invokeLater(() -> porneste());
    }

    private static void porneste(){
        DataStore date = new DataStore();
        date.dateTest();
        Cos cos = new Cos();

        CursePanel cursePanel = new CursePanel(LegendaLocuri.creeazaLegenda());
        CosPanel cosPanel = new CosPanel();
        BileteleMelePanel biletePanel = new BileteleMelePanel();
        MainFrame fereastra = new MainFrame(cursePanel,cosPanel,biletePanel);

        CosController cosController = new CosController(cosPanel,cos,date);
        BileteleMeleController bilete = new BileteleMeleController(biletePanel,date);
        CurseController curse = new CurseController(date,cursePanel,cos,cosController);

        fereastra.getTaburi().addChangeListener(e -> {
            int tab = fereastra.getTaburi().getSelectedIndex();
            if(tab==0) curse.reimprospateaza();
            if(tab==1) cosController.refresh();
            if(tab==2) bilete.refresh();
        });

        biletePanel.getModifica().addActionListener(e -> {
            Bilet b = biletePanel.getListaBilete().getSelectedValue();
            if(b==null)
                JOptionPane.showMessageDialog(fereastra,"Selectează un bilet.");
            else
                new ModificaController(fereastra,b,cos,bilete);
        });

        fereastra.setVisible(true);
    }
}
