import java.util.ArrayList;
import java.util.Scanner;

public class L701 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> temperaturas = new ArrayList<>(); 
        String[] meses = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };
        double media = 0;
        double soma = 0;

        for (int i = 0; i < 12; i++){
            System.out.print("Digite a temperatura média de " + meses[i] + ": ");
            double temp = scanner.nextDouble();
            soma += temp;
            temperaturas.add(temp);
        }

        double mediaAnual = soma/12;
        System.out.println("A temperatura média anual foi de " + mediaAnual + " graus Celsius.");
        System.out.println("Meses com a temperatura acima da média anual:");
        for (int i = 0; i < 12; i++){
            if (temperaturas.get(i) > mediaAnual){
                System.out.println(meses[i] + " - " + temperaturas.get(i));
            }
        }

    }
}
