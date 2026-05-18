import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Imprimir valor");
        //comentário : Tipos primitivos
        int numero;
        float numeroQuebrado = 5.2f;
        char letra = 'a';
        boolean ativo = true;
        if (ativo = false) {
            System.out.println("falso");
        } else {
            System.out.println("Verdadeiro");
        }
        for (int contador = 0; contador < 5; contador++) {
            //Blocos de comandos
            System.out.println(contador);
        }

        Scanner scan = new Scanner(System.in);
        System.out.println("Digite seu nome");
        String nome = scan.nextLine();
        System.out.println("Nome: " + nome);
    }
}