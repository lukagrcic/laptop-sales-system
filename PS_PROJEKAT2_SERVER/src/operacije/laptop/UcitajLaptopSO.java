/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.laptop;

import domen.Laptop;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Luka Grcic
 */
public class UcitajLaptopSO extends ApstraktnaGenerickaOperacija{
    List<Laptop> laptopovi;

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        if(kljuc==null){
            laptopovi = broker.getAll(new Laptop(), null);
        }
        else if(kljuc.equals("naziv")){
            String naziv = (String) objekat;
            laptopovi = broker.getAll(new Laptop(), " WHERE laptop.naziv='"+naziv+"'");
        }
    }

    public List<Laptop> getLaptopovi() {
        return laptopovi;
    }
    
    
    
}
