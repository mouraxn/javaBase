package org.example;

public class AulaBreakeContinue03 {
    public static void main(String[] args) {
        int numeroProcurado = 7;

        for (int i = 1; i <= 100; i++) {

            if (i == numeroProcurado) {
                System.out.println("Numero encontrado!");
                break;
            }
        }
    }
}
