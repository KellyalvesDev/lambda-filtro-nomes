import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<String> nomes = Arrays.asList("Ana", "Bruno", "Carlos", "Amanda", "Beatriz","Anastacia", "Ricardo", "Alberto");

        // Instancia a interface funcional própria usando lambda
        FiltroNome filtroLetraA = nome -> nome.startsWith("A");

        // Usa stream().filter() aplicando o filtro definido pela interface própria
        List<String> nomesFiltrados = nomes.stream()
                .filter(nome -> filtroLetraA.testar(nome))
                .toList();

        System.out.println("Nomes que começam com 'A':");
        for (String nome : nomesFiltrados) {
            System.out.println(nome);
        }
    }
}