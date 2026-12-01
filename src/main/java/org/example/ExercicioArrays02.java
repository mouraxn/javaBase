package org.example;

public class ExercicioArrays02 {
    public static void main(String[] args) {
    //  eu quero mostre no pronpt o maior numero representado. //
        int[] numeros = {15,32,8,4,27};

        int maior = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        System.out.println("Maior numero: " + maior);
    }
}
