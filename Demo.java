import java.util.ArrayList;
import java.util.Scanner;

/**
 * Demonstração da Tabela Hash.
 * Compile: javac *.java   |   Rode: java Demo
 * Aperte ENTER para avançar entre as cenas (ótimo para gravar o vídeo).
 */
public class Demo {

    static Scanner teclado = new Scanner(System.in);

    static void cena(String titulo) {
        System.out.print("\n>>> [ENTER] para a cena: " + titulo + " ");
        teclado.nextLine();
        System.out.println("============================================================");
        System.out.println(titulo);
        System.out.println("============================================================");
    }

    public static void main(String[] args) {

        // ---------------------------------------------------------------
        cena("1) A função hash transforma nomes em números de armário");
        TabelaHash t = new TabelaHash(8);
        String[] nomes = {"Ana", "Bruno", "Carla", "Diego"};
        for (String nome : nomes) {
            System.out.println("hash(\"" + nome + "\") = armário " + t.hash(nome));
        }

        // ---------------------------------------------------------------
        cena("2) Inserindo mochilas no guarda-volumes");
        t.inserir("Ana", "mochila azul");
        t.inserir("Bruno", "casaco preto");
        t.inserir("Carla", "guarda-chuva");
        t.mostrar();

        // ---------------------------------------------------------------
        cena("3) COLISÃO! Dois donos no mesmo armário (encadeamento)");
        t.inserir("Diego", "violão");
        t.inserir("Elisa", "capacete");
        t.mostrar();

        // ---------------------------------------------------------------
        cena("4) Buscando e removendo");
        System.out.println("buscar(\"Diego\")  -> " + t.buscar("Diego"));
        System.out.println("buscar(\"Zeca\")   -> " + t.buscar("Zeca") + " (não existe)");
        System.out.println("remover(\"Bruno\") -> " + t.remover("Bruno"));
        System.out.println("buscar(\"Bruno\")  -> " + t.buscar("Bruno"));
        t.mostrar();

        // ---------------------------------------------------------------
        cena("5) Lotou! O fator de carga passou de 0.75 e a tabela cresce");
        TabelaHash t2 = new TabelaHash(4);
        String[] gente = {"Ana", "Bruno", "Carla", "Diego", "Elisa", "Fabio"};
        for (int i = 0; i < gente.length; i++) {
            t2.inserir(gente[i], "item " + i);
            System.out.printf("inseri %-6s -> capacidade=%d, fator de carga=%.2f%n",
                    gente[i], t2.getCapacidade(), t2.fatorCarga());
        }
        t2.mostrar();

        // ---------------------------------------------------------------
        cena("6) BATALHA: lista comum vs tabela hash (100.000 itens)");
        int n = 100000;
        ArrayList<String> chaves = new ArrayList<>();
        TabelaHash grande = new TabelaHash(8);
        for (int i = 0; i < n; i++) {
            chaves.add("chave" + i);
            grande.inserir("chave" + i, "valor" + i);
        }

        // procuramos os últimos itens (pior caso para a lista)
        String[] alvos = new String[500];
        for (int i = 0; i < alvos.length; i++) {
            alvos[i] = "chave" + (n - 500 + i);
        }

        long inicio = System.nanoTime();
        for (String alvo : alvos) {
            for (String chave : chaves) {      // busca linear: O(n)
                if (chave.equals(alvo)) break;
            }
        }
        double tempoLista = (System.nanoTime() - inicio) / 1e9;

        inicio = System.nanoTime();
        for (String alvo : alvos) {
            grande.buscar(alvo);               // busca hash: O(1) em média
        }
        double tempoHash = (System.nanoTime() - inicio) / 1e9;

        System.out.printf("Lista comum : %.4f s%n", tempoLista);
        System.out.printf("Tabela hash : %.4f s%n", tempoHash);
        System.out.printf("A tabela hash foi ~%.0fx mais rápida!%n", tempoLista / tempoHash);
    }
}