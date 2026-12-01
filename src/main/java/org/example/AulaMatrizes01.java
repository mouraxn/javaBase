package org.example;

public class AulaMatrizes01 {
    public static void main (String[] args){
        // 2 agencias (linhas) x 3 contas (colunas)
        double[][] saldos = new double[2][3];
        // aqui mostra os saldos das agencias //

        saldos[0][0] = 1500.00;
        saldos[0][1] = 3200.50;
        saldos[0][2] = 850.00;

        saldos[1][0] = 4100.00;
        saldos[1][1] = 920.75;
        saldos[1][2] = 12500.00;

        System.out.println("Agencia 1, Conta 2: R$ "+saldos[0][2]);
        System.out.println("Agencia 2, Conta 3: R$ "+ saldos[1][0]);
    }
}
       // a cada dia estou me dedicando e gostando mais ainda doq faço //
             // cadencia sempre sera melhor que ego ou motiviçao temporarias tenha resiliencia noq faz //