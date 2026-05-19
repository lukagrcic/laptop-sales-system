/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import controller.grad.AzurirajGradController;
import controller.grad.DodajGradController;
import controller.grad.PrikaziGradController;
import controller.kupac.AzurirajKupacController;
import controller.kupac.DodajKupacController;
import controller.kupac.PrikazKupacController;
import controller.laptop.AzurirajLaptopController;
import controller.laptop.DodajLaptopController;
import controller.laptop.PrikaziLaptopController;
import controller.prodavac.AzurirajProdavcaController;
import controller.prodavac.DodajProdavcaController;
import controller.prodavac.GlavnaFormaController;
import controller.prodavac.LoginController;
import controller.prodavac.PrikazProdavcaController;
import controller.racun.AzurirajRacunController;
import controller.racun.AzurirajStavkuController;
import controller.racun.DodajRacunController;
import controller.racun.PrikazRacunController;
import controller.strSprema.AzurirajStrSpremaController;
import controller.strSprema.PrikaziStrSpremaController;
import controller.strSprema.UbaciStrSpremaController;
import domen.Prodavac;
import forme.grad.AzurirajGradForma;
import forme.grad.DodajGradForma;
import forme.grad.PrikaziGradForma;
import forme.kupac.AzurirajKupacForma;
import forme.kupac.DodajKupacForma;
import forme.kupac.PrikazKupacForma;
import forme.laptop.AzurirajLaptopForma;
import forme.laptop.DodajLaptopForma;
import forme.laptop.PrikaziLaptopForma;
import forme.prodavac.AzurirajProdavcaForma;
import forme.prodavac.DodajProdavcaForma;
import forme.prodavac.GlavnaForma;
import forme.prodavac.LoginForma;
import forme.prodavac.PrikazProdavcaForma;
import forme.racun.AzurirajRacunForma;
import forme.racun.AzurirajStavkuForma;
import forme.racun.DodajRacunForma;
import forme.racun.PrikazRacunForma;
import forme.strSprema.AzurirajStrSpremaForma;
import forme.strSprema.PrikaziStrSpremaForma;
import forme.strSprema.UbaciStrSpremaForma;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Luka Grcic
 */
public class Cordinator {
    private static Cordinator instance;
    private Prodavac ulogovani;
    private LoginController loginController;
    private GlavnaFormaController glavnaFormaKontroler;
    private PrikazProdavcaController prikazProdavcaController;
    private DodajProdavcaController dodajProdavcaController;
    private AzurirajProdavcaController azurirajProdavcaController;
    private PrikaziLaptopController prikaziLaptopController;
    private DodajLaptopController dodajLaptopController;
    private AzurirajLaptopController azurirajLaptopController;
    private PrikaziGradController prikaziGradController;
    private DodajGradController dodajGradController;
    private AzurirajGradController azurirajGradController;
    private PrikazKupacController prikazKupacController;
    private AzurirajKupacController azurirajKupacController;
    private DodajKupacController dodajKupacController;
    private PrikazRacunController prikazRacunController;
    private DodajRacunController dodajRacunController;
    private AzurirajRacunController azurirajRacunController;
    private AzurirajStavkuController azurirajStavkuController;
    private PrikaziStrSpremaController prikaziStrSpremaController;
    private AzurirajStrSpremaController azurirajStrSpremaController;
    private UbaciStrSpremaController ubaciStrSpremaController;
    private Map<String,Object> parametri;
    

    private Cordinator() {
        parametri = new HashMap<>();
    }

    public static Cordinator getInstance() {
        if(instance==null){
            instance = new Cordinator();
        }
        return instance;
    }

    public void otvoriLoginFormu() {
        loginController = new LoginController(new LoginForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaKontroler = new GlavnaFormaController(new GlavnaForma());
        glavnaFormaKontroler.otvoriFormu();
    }

    public Prodavac getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Prodavac ulogovani) {
        this.ulogovani = ulogovani;
    }

    public void otvoriPrikazProdavacaFormu() {
        prikazProdavcaController = new PrikazProdavcaController(new PrikazProdavcaForma());
        prikazProdavcaController.otvoriFormu();
    }

    public void otvoriDodajProdavacaFormu() {
        dodajProdavcaController = new DodajProdavcaController(new DodajProdavcaForma());
        dodajProdavcaController.otvoriFormu();
    }

    
    public void dodajParam(String s, Object o){
        parametri.put(s, o);
    }
    
    public Object vratiParametar(String s){
        return parametri.get(s);
    }

    public void otvoriAzurirajProdavcaFormu() {
        azurirajProdavcaController = new AzurirajProdavcaController(new AzurirajProdavcaForma());
        azurirajProdavcaController.otvoriFormu();
    }

    public void osveziFormuProdavac() {
        prikazProdavcaController.osveziFormu();
    }

    public void otvoriPrikaziLaptopFormu() {
        prikaziLaptopController = new PrikaziLaptopController(new PrikaziLaptopForma());
        prikaziLaptopController.otvoriFormu();
    }

    public void otvoriDodajLaptopFormu() {
        dodajLaptopController = new DodajLaptopController(new DodajLaptopForma());
        dodajLaptopController.otvoriFormu();
    }

    public void otvoriAzurirajLaptopFormu() {
        azurirajLaptopController = new AzurirajLaptopController(new AzurirajLaptopForma());
        azurirajLaptopController.otvoriFormu();
    }

    public void osveziFormuLaptop() {
        prikaziLaptopController.osveziFormu();
    }

    public void otvoriPrikaziGradFormu() {
        prikaziGradController = new PrikaziGradController(new PrikaziGradForma());
        prikaziGradController.otvoriFormu();
    }

    public void otvoriDodajGradFormu() {
        dodajGradController = new DodajGradController(new DodajGradForma());
        dodajGradController.otvoriFormu();
    }

    public void otvoriIzmeniGradFormu() {
        azurirajGradController = new AzurirajGradController(new AzurirajGradForma());
        azurirajGradController.otvoriFormu();
    }

    public void osveziFormuGrad() {
        prikaziGradController.osveziFormu();
    }

    public void otvoriPrikaziKupacFormu() {
        prikazKupacController = new PrikazKupacController(new PrikazKupacForma());
        prikazKupacController.otvoriFormu();
    }

    public void otvoriAzurirajKupacFormu() {
        azurirajKupacController = new AzurirajKupacController(new AzurirajKupacForma());
        azurirajKupacController.otvoriFormu();
    }

    public void osveziFormuKupac() {
        prikazKupacController.osveziFormu();
    }

    public void otvoriDodajKupacFormu() {
        dodajKupacController = new DodajKupacController(new DodajKupacForma());
        dodajKupacController.otvoriFormu();
    }

    public void otvoriPrikaziRacunFormu() {
        prikazRacunController = new PrikazRacunController(new PrikazRacunForma());
        prikazRacunController.otvoriFormu();
    }

    public void otvoriDodajRacunFormu() {
        dodajRacunController = new DodajRacunController(new DodajRacunForma());
        dodajRacunController.otvoriFormu();
    }

    public void otvoriAzurirajRacunFormu() {
        azurirajRacunController = new AzurirajRacunController(new AzurirajRacunForma());
        azurirajRacunController.otvoriFormu();
    }

    public void otvoriAzurirajStavkuFormu() {
        azurirajStavkuController = new AzurirajStavkuController(new AzurirajStavkuForma());
        azurirajStavkuController.otvoriFormu();
    }


    public void izmeniStavku() {
        azurirajRacunController.izmeniStavku();
    }

    public void osveziFormuRacun() {
        prikazRacunController.osveziFormu();
    }

    public void otvoriPrikaziStrSpremaFormu() {
        prikaziStrSpremaController = new PrikaziStrSpremaController(new PrikaziStrSpremaForma());
        prikaziStrSpremaController.otvoriFormu();
    }

    public void otvoriIzmeniStrSpremaFormu() {
        azurirajStrSpremaController = new AzurirajStrSpremaController(new AzurirajStrSpremaForma());
        azurirajStrSpremaController.otvoriFormu();
    }

    public void osveziFormuStrSprema() {
        prikaziStrSpremaController.osveziFormu();
    }

    public void otvoriDodajStrSpremaFormu() {
        ubaciStrSpremaController = new UbaciStrSpremaController(new UbaciStrSpremaForma());
        ubaciStrSpremaController.otvoriFormu();
    }

    public void otvoriRacunZaPrikazFormu() {
        azurirajRacunController = new AzurirajRacunController(new AzurirajRacunForma());
        azurirajRacunController.otvoriFormuZaPrikaz();
    }

    public void otvoriKupacZaPrikazFormu() {
        azurirajKupacController = new AzurirajKupacController(new AzurirajKupacForma());
        azurirajKupacController.otvoriFormuZaPrikaz();
    }
    
    
}
