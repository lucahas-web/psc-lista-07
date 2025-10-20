import java.util.ArrayList;
import java.util.Scanner;

public class L702 {
    public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);
    ArrayList<String> perguntas = new ArrayList<>();
    int classificacao = 0;

    perguntas.add("Telefonou para a vítima?");
    perguntas.add("Esteve no local do crime?");
    perguntas.add("Mora perto da vítima?");
    perguntas.add("Devia para a vítima?");
    perguntas.add("Já trabalhou com a vítima?");

    for (int i = 0; i < perguntas.size(); i++){
        System.out.println(perguntas.get(i) + " Responda com s/n: ");
        String resposta = scanner.next().trim().toLowerCase();
        if (resposta.equals("s")){
            classificacao++;
        }
    }
    if (classificacao == 2){
        System.out.println("Classificação: suspeito.");
    } else if (classificacao == 3 || classificacao == 4){
        System.out.println("Classificação: cúmplice.");
    } else if (classificacao == 5){
        System.out.println("Classificação: assassino.");
    } else {
        System.out.println("Classificação: inocente.");
    }
    }
}
