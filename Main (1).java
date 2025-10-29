import java.util.Random;

public class MenorElementoVetor {
    public static void main(String[] args) {
        Random random = new Random();
        int[] numeros = new int[10];
        
        
        System.out.println("Números sorteados:");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(10) + 1; // números entre 1 e 10
            System.out.print(numeros[i] + " ");
        }
        
     
        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        
        System.out.println("\nMenor número do vetor: " + menor);
    }
}
//Vinicius de Souza Vieira 