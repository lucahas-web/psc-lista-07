import java.util.ArrayList;
import java.util.Scanner;

public class L703 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();
        double nota = 0;
        double soma = 0;
        double media = 0;

        System.out.println("Digite as notas(-1 encerra): ");

        while (true) {
            nota = scanner.nextDouble();

            if (nota == -1){
                break;
            }
            notas.add(nota);
            soma += nota;
        }

        media = soma/notas.size();
        System.out.println("Foram lidas " + notas.size() + " notas.");
        System.out.println("A soma das notas é " + soma + ".");
        System.out.println("A média das notas é " + media + ".");
        System.out.println("Notas inseridas:");
        for (int i = 0; i < notas.size(); i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas.get(i));
        }
        System.out.println("Notas inseridas, na ordem inversa:");
        for (int i = notas.size() - 1; i >= 0; i--) {
            System.out.println("Nota " + (i + 1) + ": " + notas.get(i));
        }

        int acimaMedia = 0;
        int abaixoSete = 0;

        for (double n : notas) {
            if (n > media) acimaMedia++;
            if (n < 7) abaixoSete++;
        }

        System.out.println("Quantidade de notas acima da média: " + acimaMedia);
        System.out.println("Quantidade de notas abaixo de 7: " + abaixoSete);

        scanner.close();
        System.out.println("Fim do programa. Escutem Ego Death at a Bachelorette Party da Hayley Williams.");
    }
}
