//import para gerador randomico
import java.util.Random;

public class NumGer {
    public static void main(String[] args) {
        //importação do random sendo atribuída ao título 'gerador'
        Random gerador = new Random();
        //definição de 'i'
 //       int i = 0;
        //looping/tudo que estiver dentro dos parâmetros será a condição de true or false
 //       while(i < 9){
            //int definido
 //           int numero = gerador.nextInt(10);
 //           System.out.println(numero);
            //modificação do valor de i para que chegue próximo a condição false
 //           i++;
        //looping em 'for'
        //'for (;;)' >looping infinito


        // 1-instrução do int | 2 - condição lógica | 3 - o que vai acontecer com a variável //
        for (int i = 0; i < 5; i++){
            int number = gerador.nextInt(10);
            System.out.println(number);
            // 'i++' ou 'i = i + 1;'
        }
    }
    }