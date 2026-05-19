/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.prodavac;

import domen.Prodavac;
import forme.prodavac.PrikazProdavcaForma;
import forme.model.ModelTabeleProdavac;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Luka Grcic
 */
public class PrikazProdavcaController {
    private final PrikazProdavcaForma ppf;

    public PrikazProdavcaController(PrikazProdavcaForma ppf) {
        this.ppf = ppf;
        addActionListeners();
    }

    private void addActionListeners() {
        
        ppf.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = ppf.getjTableProdavci().getSelectedRow();
                if(red==-1){
                    System.out.println("Niste selektovani prodavca");
                    JOptionPane.showMessageDialog(ppf, "Sistem ne moze da obrise prodavca", "Greska", JOptionPane.WARNING_MESSAGE);
                }else{
                    ModelTabeleProdavac mtp = (ModelTabeleProdavac) ppf.getjTableProdavci().getModel();
                    Prodavac p = mtp.getLista().get(red);
                    try{
                        komunikacija.Komunikacija.getInstance().obrisiProdavca(p);
                        JOptionPane.showMessageDialog(ppf, "Sistem je obrisao prodavca", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                        pripremiFormu();
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(ppf, "Sistem ne moze da obrise prodavca", "Greska", JOptionPane.WARNING_MESSAGE);
                    }
                    
                }
            }
        });
        
        ppf.addBtnAzurirajActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = ppf.getjTableProdavci().getSelectedRow();
                if(red==-1){
                    JOptionPane.showMessageDialog(ppf, "Sistem ne moze da nadje prodavca", "Greska", JOptionPane.WARNING_MESSAGE);
                }else{
                    ModelTabeleProdavac mtp = (ModelTabeleProdavac) ppf.getjTableProdavci().getModel();
                    Prodavac p = mtp.getLista().get(red);
                    JOptionPane.showMessageDialog(ppf, "Sistem je nasao prodavca", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().dodajParam("prodavac", p);
                    cordinator.Cordinator.getInstance().otvoriAzurirajProdavcaFormu();
                }
            }
        });
        
        ppf.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String prezime = ppf.getjTextFieldPrezime().getText().trim().toLowerCase();
                if (!prezime.matches("[a-zA-ZčćžšđČĆŽŠĐ]+")) {
                    JOptionPane.showMessageDialog(ppf, "Sistem ne moze da pronadje prodavca", "Greska", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try{
                    List<Prodavac> prodavci = komunikacija.Komunikacija.getInstance().ucitajProdavce(prezime);
                    if(prodavci.size()>0){
                        JOptionPane.showMessageDialog(ppf, "Sistem je pronasao prodavca", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                        ModelTabeleProdavac mtp = new ModelTabeleProdavac(prodavci);
                        ppf.getjTableProdavci().setModel(mtp);
                    }
                    else{
                        JOptionPane.showMessageDialog(ppf, "Sistem ne moze da pronadje prodavca", "Greska", JOptionPane.WARNING_MESSAGE);
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(ppf, "Sistem ne moze da pronadje prodavca", "Greska", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        ppf.addBtnRefreshActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                osveziFormu();
            }
        });
    }

    public void otvoriFormu() {
        pripremiFormu();
        ppf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Prodavac> prodavci = komunikacija.Komunikacija.getInstance().ucitajProdavce();
        ModelTabeleProdavac mtp = new ModelTabeleProdavac(prodavci);
        ppf.getjTableProdavci().setModel(mtp);
    }

    public void osveziFormu() {
        pripremiFormu();
    }

    
    
}
