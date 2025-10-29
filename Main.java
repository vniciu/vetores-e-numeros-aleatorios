import java.util.Scanner;

public class Vetores {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
       
        int[] numeros = new int[10];
        
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        // (a) Números pares
        System.out.println("\nNúmeros pares:");
        for (int num : numeros) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }

        // (b) Números ímpares
        System.out.println("\n\nNúmeros ímpares:");
        for (int num : numeros) {
            if (num % 2 != 0) {
                System.out.print(num + " ");
            }
        }

       
        entrada.nextLine(); // limpar o buffer
        String[] nomes = new String[5];
        
        System.out.println("\n\nDigite 5 nomes:");
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome " + (i + 1) + ": ");
            nomes[i] = entrada.nextLine();
        }

        // (a) Imprimir nomes do último para o primeiro
        System.out.println("\nNomes do último para o primeiro:");
        for (int i = nomes.length - 1; i >= 0; i--) {
            System.out.println(nomes[i]);
        }

        // (b) Imprimir o primeiro e o último nome
        System.out.println("\nPrimeiro nome: " + nomes[0]);
        System.out.println("Último nome: " + nomes[nomes.length - 1]);
        
        entrada.close();
    }
}
// Vinicius de Souza Vieira 
