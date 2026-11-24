package org.example;

public class AulaSwitchCase02 {
    public static void main (String[] args){
     // vou simular uma loja de bebidas lanchonete na real
        int opçao = 3 ;

        switch (opçao){
            case 1 :
                System.out.println("cafe preto ");
                break;
            case 2:
                System.out.println("cha");
                break;
            case 3 :
                System.out.println("suco");
                break;
            default:
                System.out.println("opçao invalida");
      // eu achei interessante essa aula de switch
        }
    }
}