package org.example;

public class AulaMatrizesParte3 {
    public static void main (String[] args){
        int [][] turmas = new int[3][];

        turmas[0] = new int[2]; // 2 alunos na turma 0
        turmas[1] =  new int[4]; // 4 alunos na turma 1
        turmas[2] =  new int[1]; // 1 aluno na turma 2

        turmas [0][0]  = 8;
        turmas [0][1]  = 9;
        turmas [1][3]  = 10;
        turmas [2][0]  = 7;

        for (int i = 0; i <turmas.length; i++){
            for (int j = 0; j < turmas[i].length; j++){
                System.out.println(turmas[i][j]+" ");
            }
            System.out.println(); // quebra de linha ao fim de cada linha da matriz
        }
    }
}
