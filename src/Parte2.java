import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Parte2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite Nome-Sexo separados por vírgula (Ex: Rodrigo-M, Luana-F):");
        String entrada = scanner.nextLine();

        String[] pessoas = entrada.split(",");

        List<String> masculinos = new ArrayList<>();
        List<String> femininos = new ArrayList<>();

        for (String item : pessoas) {
            String[] dados = item.trim().split("-");
            String nome = dados[0];
            String sexo = dados[1].toUpperCase();

            if (sexo.equals("M")) {
                masculinos.add(nome);
            } else if (sexo.equals("F")) {
                femininos.add(nome);
            }
        }

        System.out.println("--- Grupo Masculino ---");
        System.out.println(masculinos);

        System.out.println("--- Grupo Feminino ---");
        System.out.println(femininos);
    }
}