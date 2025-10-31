//Leitura e exibição de vetor: Crie um programa que leia 10 números inteiros e os exiba na ordem em que foram digitados.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetor = new int[10];

        for (int i = 0; i < vetor.length; i ++){
            System.out.println("Digite um número: ");
            vetor[i]= scanner.nextInt();
        }

        System.out.println("Você digitou os seguintes números:");
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }   
    }
    
}