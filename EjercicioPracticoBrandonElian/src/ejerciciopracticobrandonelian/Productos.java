/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopracticobrandonelian;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class Productos {
    private String tipoProducto;
    private int cantidadProductos;

    public Productos(String tipoProducto, int cantidadProduc) {
        this.tipoProducto = tipoProducto;
        this.cantidadProductos = cantidadProduc;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }

    public void setCantidadProductos(int cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }
    
}
