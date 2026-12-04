package org.example;

public class ExemploMatrizSaldo02 {
    public static void main(String[] args){
        double [][] saldos = {
                {1200.50 , 1350.00},
                {800.00,950.25}
        };
        for (int mes = 0 ; mes < saldos [0].length; mes++){
            System.out.println(saldos[0][mes]);
        }
    }
}
