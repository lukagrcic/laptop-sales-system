/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.Racun;
import domen.StavkaRacuna;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Luka Grcic
 */
public class AzurirajRacunSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        if(objekat==null || !(objekat instanceof Racun)){
            throw new Exception("Sistem ne moze da nadje racun po zadatim kriterijumima");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        Racun r = (Racun)objekat;
        
        broker.edit(r);
        
        for (StavkaRacuna sr : r.getStavke()) {
            if(sr.getStatus()==1){
                broker.edit(sr);
            }
            if(sr.getStatus()==2){
                broker.add(sr);
            }
            if(sr.getStatus()==3){
                broker.delete(sr);
            }
        }
        
    }
    
}
