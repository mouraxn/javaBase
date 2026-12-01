package org.example;

public class ExercicioArrays03 {
    public static void main (String[] args){
        // vou criar uma aqui pra armazenar saldo de pelo menos 5 pessoas ae //

        double [] saldos = {1500.90,2323.22,2256.43,3232.343,23433.32};

          for (int i = 0; i <saldos.length; i++ ){
              System.out.println("Cliente"+ (i+1 )+": R$ " + saldos[i]);
          }
    }
}
