/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciopracticobrandonelian;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class EjercicioPracticoBrandonElian {

    public static void main(String[] args) {
        int cantidadProductos=0;
        cantidadProductos=Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos: "));
        
        matriz matriz1 = new matriz(cantidadProductos, cantidadProductos);
        Productos productos[] = new Productos[cantidadProductos];
        
        for (int i = 0; i < productos.length; i++) {
            String tipoProducto=JOptionPane.showInputDialog("Ingrese el nombre del producto: ");
            productos[i]= new Productos(tipoProducto, cantidadProductos);
        }
        
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < productos.length; i++) {
            resultado.append(productos[i].getTipoProducto());
        }
        resultado.append("\n");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < cantidadProductos; j++) {
                resultado.append(productos[i].getTipoProducto());
            }
        }
        JOptionPane.showMessageDialog(null, resultado+"\n"+matriz1.llenarMatriz());
    }
}

