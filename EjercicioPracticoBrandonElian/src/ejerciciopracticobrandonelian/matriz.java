/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopracticobrandonelian;

import java.util.Random;

/**
 *
 * @author Laboratorio
 */
public class matriz {
    int Matriz;
    int cantidadProductos;
    String resulta;

    public matriz(int Matriz, int cantidadProductos) {
        this.Matriz = Matriz;
        this.cantidadProductos = cantidadProductos;
    }

    public String llenarMatriz(){
        StringBuilder result = new StringBuilder();
        int matriz[][]=new int[cantidadProductos][7];
        for (int i = 0; cantidadProductos < 10; i++) {
            for (int j = 0; j < 7; j++) {
                Random numeroAleatorio = new Random();       
                matriz[i][j]=numeroAleatorio.nextInt(1, 100);
            }
        }
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < cantidadProductos; j++) {
                result.append(matriz[i][cantidadProductos]);
                }
                result.append("\n"); 
        }
        return result.toString();
    }
}
