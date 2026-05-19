/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.laptop;

import cordinator.Cordinator;
import domen.Laptop;
import forme.laptop.AzurirajLaptopForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Luka Grcic
 */
public class AzurirajLaptopController {
    private final AzurirajLaptopForma alf;

    public AzurirajLaptopController(AzurirajLaptopForma alf) {
        this.alf = alf;
        addActionListener();
    }
    

    private void addActionListener() {
        alf.azurirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                azuriraj(e);
            }

            private void azuriraj(ActionEvent e) {
                int id = Integer.parseInt(alf.getjTextFieldId().getText().trim());
                
                String naziv = alf.getjTextFieldNaziv().getText().trim();
                
                double cena;
                
                try {
                    cena = Double.parseDouble(alf.getjTextFieldCena().getText().trim());
                } catch (NumberFormatException ex) {
                    System.out.println("Greska, cena mora da bude broj");
                    JOptionPane.showMessageDialog(alf, "Sistem ne moze da sacuva laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String opis = alf.getjTextAreaOpis().getText().trim();
                
                Laptop l = new Laptop(id,naziv,cena,opis);
                try{
                    Komunikacija.getInstance().azurirajLaptop(l);
                    JOptionPane.showMessageDialog(alf, "Sistem je sacuvao laptop", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                    
                    alf.dispose();
                }catch(Exception ex){
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(alf, "Sistem ne moze da sacuva laptop", "Greska", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
    
    
    public void otvoriFormu() {
        pripremiFormu();
        alf.setVisible(true);
    }

    private void pripremiFormu() {
        Laptop l = (Laptop) Cordinator.getInstance().vratiParametar("laptop");
        alf.getjTextFieldId().setText(l.getIdLaptop()+"");
        alf.getjTextFieldId().setEnabled(false);
        alf.getjTextFieldNaziv().setText(l.getNaziv());
        alf.getjTextFieldCena().setText(l.getCena()+"");
        alf.getjTextAreaOpis().setText(l.getOpis());
    }
    
}
