package org.example;

public class ExemploMatrizSaldos01 {
    public static void main(String[] args){
        double [][] saldos = {
                {1200.50, 1350.00}, // Conta 1: janeiro , fevereiro
                {800.00,950.25}    // Conta 2 : janeiro , fevereiro
        };
        System.out.println(saldos[0][0]);
        System.out.println(saldos[1][0]);
    }
}
