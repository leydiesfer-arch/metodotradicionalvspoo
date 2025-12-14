/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.metodotradicional;

/**
 *
 * @author LEYDI
 */
public class Metodotradicional {

    public static void main(String[] args) {
    String[] ciudades = {"Jujan", "Ls Libertad"}; 
    String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
    String[] semanas = {"Semana 1", "Semana 2"};

    double[][][] temperaturas = {
        {
            {31, 32, 33, 30, 29, 28, 25},
            {28, 33, 31, 30, 25, 31, 30}
        },
        {
            {24, 24, 23, 21, 25, 26, 30},
            {24, 29, 26, 22, 24, 16, 22}
        }
    };

    for (int ciudad = 0; ciudad < ciudades.length; ciudad++) {
        System.out.println("Ciudad: " + ciudades[ciudad]);
        for (int semana = 0; semana < semanas.length; semana++) {
            double suma = 0;
            for (int dia = 0; dia < dias.length; dia++) {
                suma += temperaturas[ciudad][semana][dia];
            }
            double promedio = suma / dias.length;
            System.out.println("Promedio de temperatura en " + semanas[semana] + ": " + promedio);
        }
        System.out.println();
    }
 }   
}
 
