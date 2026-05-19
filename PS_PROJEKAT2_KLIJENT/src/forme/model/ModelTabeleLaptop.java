/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.model;

import domen.Laptop;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Luka Grcic
 */
public class ModelTabeleLaptop extends AbstractTableModel{
    private List<Laptop> lista = new ArrayList<>();
    private String[] kolone = {"id","naziv","cena","opis"};

    public ModelTabeleLaptop() {
    }

    public ModelTabeleLaptop(List<Laptop> lista) {
        this.lista = lista;
    }
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Laptop l = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return l.getIdLaptop();
            case 1:
                return l.getNaziv();
            case 2:
                return l.getCena();
            case 3:
                return l.getOpis();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Laptop> getLista() {
        return lista;
    }
    
    
    
}
