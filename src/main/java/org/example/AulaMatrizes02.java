package org.example;

public class AulaMatrizes02 {
    public static void main (String[] args){
         // aqui irei  mostrar os limites de credito //
        // vamos ter 3 clientes (linhas tbm) x 2 cartoes (colunas)

        int [][] limites = {
                {2000,5000},
                {1500,3000},
                {8000,15000}
        };
        for (int linha = 0;linha < limites.length; linha++){
            for (int coluna = 0 ; coluna < limites[linha].length; coluna++){
                System.out.println("Cliente"+ (linha + 1 )
                + " | Cartao"+ (coluna + 1 )
                +": R$"+limites[linha][coluna]);

            }
        }
    }
}
