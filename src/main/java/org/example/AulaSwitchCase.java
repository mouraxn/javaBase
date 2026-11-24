package org.example;

public class AulaSwitchCase {
     public static void main (String[] args){
         int dia = 2; // vai quardar o numero do dia

         switch (dia){  // examina o valor guardado em  variavel dia
             case 1: // se o valor representar a variavel , ela vai mandar a mensagem
                 System.out.println("segunda ");
                 break; //  serve pra nao executar os proximos cases
             case 2:// caso o valor da variavel seja 2 vai retonar a mensagem
                 System.out.println("terça");
                 break;// para por aqui
             default:// caso nenhum numero seja corresponda
                 System.out.println("Dia invalido ");
         }
     }
}
  // agr um erro comum que eu nao posso cometer , seria eu esquecer o break.
  // ou eu tbm por o case errado.