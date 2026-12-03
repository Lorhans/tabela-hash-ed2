/**
 * Tabela Hash com Encadeamento
 * Trabalho de Estruturas de Dados 2 - Unipê - Prof. Ed
 *
 * Ideia: guardar pares (chave -> valor) de um jeito que buscar,
 * inserir e remover sejam, em média, O(1).
 */
public class TabelaHash {

    /** Um elemento da fila (lista encadeada) de um balde. */
    private static class No {
        String chave;   // ex.: "Maria"
        String valor;   // ex.: "mochila azul"
        No proximo;     // aponta para o próximo da fila (ou null)

        No(String chave, String valor) {
            this.chave = chave;
            this.valor = valor;
        }
    }

    private No[] baldes;     // cada posição guarda o início de uma fila
    private int capacidade;  // quantidade de "armários" (baldes)
    private int tamanho;     // quantos itens existem no total

    public TabelaHash(int capacidade) {
        this.capacidade = capacidade;
        this.baldes = new No[capacidade];
        this.tamanho = 0;
    }

    // ------------------------------------------------------------------
    // 1) FUNÇÃO HASH: transforma qualquer texto em um número de 0 a capacidade-1
    // ------------------------------------------------------------------
    public int hash(String chave) {
        int h = 0;
        for (int i = 0; i < chave.length(); i++) {
            // multiplicar por 31 "embaralha" bem as letras
            h = h * 31 + chave.charAt(i);
        }
        // h pode estourar o int e ficar negativo; floorMod garante resultado >= 0
        return Math.floorMod(h, capacidade);
    }

    // ------------------------------------------------------------------
    // 2) FATOR DE CARGA: o quão lotada a tabela está (itens / armários)
    // ------------------------------------------------------------------
    public double fatorCarga() {
        return (double) tamanho / capacidade;
    }

    public int getCapacidade() {
        return capacidade;
    }

    // ------------------------------------------------------------------
    // 3) INSERIR: calcula o balde e coloca o item na fila dele
    // ------------------------------------------------------------------
    public void inserir(String chave, String valor) {
        int indice = hash(chave);
        No atual = baldes[indice];

        // Se a chave já existe, só atualiza o valor (não duplica)
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                atual.valor = valor;
                return;
            }
            atual = atual.proximo;
        }

        // Chave nova: entra no INÍCIO da fila (custo O(1))
        No novo = new No(chave, valor);
        novo.proximo = baldes[indice];
        baldes[indice] = novo;
        tamanho++;

        // Tabela lotada? Hora de aumentar para manter a velocidade
        if (fatorCarga() > 0.75) {
            redimensionar();
        }
    }

    // ------------------------------------------------------------------
    // 4) BUSCAR: vai direto no balde certo e só procura na fila dele
    // ------------------------------------------------------------------
    public String buscar(String chave) {
        No atual = baldes[hash(chave)];
        while (atual != null) {
            if (atual.chave.equals(chave)) {
                return atual.valor;
            }
            atual = atual.proximo;
        }
        return null; // não achou
    }

    // ------------------------------------------------------------------
    // 5) REMOVER: acha o item na fila e "pula" ele (religa os ponteiros)
    // ------------------------------------------------------------------
    public boolean remover(String chave) {
        int indice = hash(chave);
        No atual = baldes[indice];
        No anterior = null;

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                if (anterior == null) {
                    baldes[indice] = atual.proximo;   // era o primeiro da fila
                } else {
                    anterior.proximo = atual.proximo; // pula o removido
                }
                tamanho--;
                return true;
            }
            anterior = atual;
            atual = atual.proximo;
        }
        return false;
    }

    // ------------------------------------------------------------------
    // 6) REDIMENSIONAR (rehash): dobra os armários e reorganiza tudo
    // ------------------------------------------------------------------
    private void redimensionar() {
        No[] antigos = baldes;
        capacidade *= 2;
        baldes = new No[capacidade];
        tamanho = 0;

        for (No atual : antigos) {            // percorre os baldes antigos
            while (atual != null) {
                inserir(atual.chave, atual.valor); // recalcula o hash
                atual = atual.proximo;
            }
        }
    }

    // ------------------------------------------------------------------
    // Extra: desenha a tabela no terminal (ótimo para o vídeo)
    // ------------------------------------------------------------------
    public void mostrar() {
        System.out.printf("--- capacidade=%d | itens=%d | fator de carga=%.2f ---%n",
                capacidade, tamanho, fatorCarga());
        for (int i = 0; i < capacidade; i++) {
            StringBuilder fila = new StringBuilder();
            No atual = baldes[i];
            while (atual != null) {
                if (fila.length() > 0) fila.append(" -> ");
                fila.append("[").append(atual.chave).append(": ").append(atual.valor).append("]");
                atual = atual.proximo;
            }
            System.out.println("  balde " + i + ": " + (fila.length() == 0 ? "(vazio)" : fila));
        }
    }
}