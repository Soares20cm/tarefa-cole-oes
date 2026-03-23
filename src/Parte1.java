import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Parte1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os nomes separados por vírgula (Ex: João, Maria, Ana):");
        String entrada = scanner.nextLine();

        // O comando split corta a string onde houver a vírgula
        String[] nomesArray = entrada.split(",");
        List<String> listaNomes = new ArrayList<>();

        for (String nome : nomesArray) {
            listaNomes.add(nome.trim()); // trim() remove espaços extras
        }

        // Ordenação alfabética
        Collections.sort(listaNomes);

        System.out.println("Nomes ordenados: " + listaNomes);
    }
}