import java.util.ArrayList;
import java.util.Scanner;

public class L704 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Double> vendas = new ArrayList<>();
        double venda;
        
        System.out.println("Digite as vendas brutas dos vendedores (-1 para encerrar):");

        while (true) {
            venda = scanner.nextDouble();
            if (venda == -1) break;
            vendas.add(venda);
        }

        int[] contadores = new int[9]; 

        for (double v : vendas) {
            double salario = 200 + 0.09 * v;

            if (salario >= 200 && salario <= 299) contadores[0]++;
            else if (salario <= 399) contadores[1]++;
            else if (salario <= 499) contadores[2]++;
            else if (salario <= 599) contadores[3]++;
            else if (salario <= 699) contadores[4]++;
            else if (salario <= 799) contadores[5]++;
            else if (salario <= 899) contadores[6]++;
            else if (salario <= 999) contadores[7]++;
            else contadores[8]++; 
        }

        String[] intervalos = {
            "$200 - $299",
            "$300 - $399",
            "$400 - $499",
            "$500 - $599",
            "$600 - $699",
            "$700 - $799",
            "$800 - $899",
            "$900 - $999",
            "$1000 ou mais"
        };

        System.out.println("\nQuantidade de vendedores por faixa salarial:");
        for (int i = 0; i < contadores.length; i++) {
            System.out.printf("%s: %d\n", intervalos[i], contadores[i]);
        }

        scanner.close();
    }
}
