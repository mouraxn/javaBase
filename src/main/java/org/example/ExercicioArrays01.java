package org.example;

public class ExercicioArrays01 {
    public static void main(String[] args) {
        // aqui eu vou somar todos os valores //

        int[] valores = {10, 20, 30, 40, 50};

        int soma = 0;

        for (int i = 0; i < valores.length; i++  ){
            soma += valores[i];
        }
        System.out.println("soma: "+ soma);
    }
}