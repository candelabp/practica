package org.example;

import java.util.Random;

public class Main {
    static void main() {
        int suma=0;
        int promedio=0;

        for (int i = 1; i <= 500; i++) {

            Random generadorAleatorios = new Random();
            int numeroAleatorio = 10+generadorAleatorios.nextInt(1000);
            suma =suma+ numeroAleatorio;
            promedio = suma/i;



        }
        System.out.println("La suma de los numeros es: "+suma);
        System.out.println("El promedio de los número es: " + promedio);
    }
}
