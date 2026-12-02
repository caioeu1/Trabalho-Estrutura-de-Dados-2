import java.util.ArrayList;
import java.util.List;

/**
 * Árvore Binária de Busca (BST) genérica.
 *
 * Propriedade fundamental: para todo nó,
 *   - tudo na subárvore esquerda  < valor do nó
 *   - tudo na subárvore direita   > valor do nó
 *
 * Complexidade (h = altura da árvore):
 *   - Árvore balanceada:  h = O(log n)  -> inserir/buscar/remover em O(log n)
 *   - Pior caso (degenerada, vira lista): h = O(n) -> operações em O(n)
 */
public class ArvoreBST<T extends Comparable<T>> {

    private No<T> raiz;
    private int tamanho;

    // Flags auxiliares para saber se a operação recursiva teve efeito
    private boolean inseriu;
    private boolean removeu;

    public ArvoreBST() {
        this.raiz = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() { return raiz == null; }
    public int tamanho()       { return tamanho; }

    // ------------------------------------------------------------------
    // INSERÇÃO
    // ------------------------------------------------------------------

    /** Insere um valor. Retorna false se ele já existia (duplicatas são ignoradas). */
    public boolean inserir(T valor) {
        inseriu = false;
        raiz = inserir(raiz, valor);
        if (inseriu) tamanho++;
        return inseriu;
    }

    private No<T> inserir(No<T> no, T valor) {
        // Caso base: achamos o lugar vazio, então criamos o nó aqui
        if (no == null) {
            inseriu = true;
            return new No<>(valor);
        }

        int cmp = valor.compareTo(no.valor);
        if (cmp < 0) {
            no.esquerda = inserir(no.esquerda, valor);  // menor -> vai pra esquerda
        } else if (cmp > 0) {
            no.direita = inserir(no.direita, valor);    // maior -> vai pra direita
        }
        // cmp == 0: duplicata, não faz nada

        // Devolvemos o próprio nó para manter as ligações do pai intactas
        return no;
    }

    // ------------------------------------------------------------------
    // BUSCA
    // ------------------------------------------------------------------

    public boolean contem(T valor) {
        return buscar(valor) != null;
    }

    /** Busca iterativa: a cada passo descartamos metade (se balanceada) da árvore. */
    public No<T> buscar(T valor) {
        No<T> atual = raiz;
        while (atual != null) {
            int cmp = valor.compareTo(atual.valor);
            if (cmp == 0) return atual;           // achou
            atual = (cmp < 0) ? atual.esquerda    // vai pra esquerda
                              : atual.direita;    // vai pra direita
        }
        return null;                              // chegou numa folha sem achar
    }

    // ------------------------------------------------------------------
    // MÍNIMO E MÁXIMO
    // ------------------------------------------------------------------

    /** O menor valor está sempre no nó mais à esquerda. */
    public T minimo() {
        if (raiz == null) return null;
        return minimo(raiz).valor;
    }

    /** O maior valor está sempre no nó mais à direita. */
    public T maximo() {
        if (raiz == null) return null;
        No<T> atual = raiz;
        while (atual.direita != null) atual = atual.direita;
        return atual.valor;
    }

    private No<T> minimo(No<T> no) {
        while (no.esquerda != null) no = no.esquerda;
        return no;
    }

    // ------------------------------------------------------------------
    // REMOÇÃO (3 casos)
    // ------------------------------------------------------------------

    /** Remove um valor. Retorna false se ele não existia. */
    public boolean remover(T valor) {
        removeu = false;
        raiz = remover(raiz, valor);
        if (removeu) tamanho--;
        return removeu;
    }

    private No<T> remover(No<T> no, T valor) {
        // Caso base: valor não está na árvore
        if (no == null) return null;

        int cmp = valor.compareTo(no.valor);

        if (cmp < 0) {
            no.esquerda = remover(no.esquerda, valor);
        } else if (cmp > 0) {
            no.direita = remover(no.direita, valor);
        } else {
            // Encontramos o nó a ser removido
            removeu = true;

            // CASO 1: nó folha (sem filhos) -> simplesmente some
            if (no.esquerda == null && no.direita == null) {
                return null;
            }

            // CASO 2: só um filho -> o filho "sobe" e ocupa o lugar do nó
            if (no.esquerda == null) return no.direita;
            if (no.direita == null)  return no.esquerda;

            // CASO 3: dois filhos -> substituímos pelo SUCESSOR IN-ORDER
            // (menor valor da subárvore direita). Ele é o menor valor que ainda
            // é maior que todos da esquerda, então a regra da BST se mantém.
            No<T> sucessor = minimo(no.direita);
            no.valor = sucessor.valor;                           // copia o valor
            // Remove o sucessor da subárvore direita (ele tem no máximo 1 filho)
            boolean antes = removeu;
            no.direita = remover(no.direita, sucessor.valor);
            removeu = antes;
        }
        return no;
    }

    // ------------------------------------------------------------------
    // PERCURSOS
    // ------------------------------------------------------------------

    /** Pré-ordem: RAIZ, esquerda, direita. Útil para copiar/serializar a árvore. */
    public List<T> preOrdem() {
        List<T> resultado = new ArrayList<>();
        preOrdem(raiz, resultado);
        return resultado;
    }

    private void preOrdem(No<T> no, List<T> lista) {
        if (no == null) return;
        lista.add(no.valor);          // visita a raiz ANTES dos filhos
        preOrdem(no.esquerda, lista);
        preOrdem(no.direita, lista);
    }

    /** Em-ordem: esquerda, RAIZ, direita. Devolve os valores ORDENADOS! */
    public List<T> emOrdem() {
        List<T> resultado = new ArrayList<>();
        emOrdem(raiz, resultado);
        return resultado;
    }

    private void emOrdem(No<T> no, List<T> lista) {
        if (no == null) return;
        emOrdem(no.esquerda, lista);
        lista.add(no.valor);          // visita a raiz ENTRE os filhos
        emOrdem(no.direita, lista);
    }

    /** Pós-ordem: esquerda, direita, RAIZ. Útil para apagar a árvore (filhos primeiro). */
    public List<T> posOrdem() {
        List<T> resultado = new ArrayList<>();
        posOrdem(raiz, resultado);
        return resultado;
    }

    private void posOrdem(No<T> no, List<T> lista) {
        if (no == null) return;
        posOrdem(no.esquerda, lista);
        posOrdem(no.direita, lista);
        lista.add(no.valor);          // visita a raiz DEPOIS dos filhos
    }

    // ------------------------------------------------------------------
    // ALTURA (para mostrar na prática o efeito do balanceamento)
    // ------------------------------------------------------------------

    /** Altura em número de níveis: árvore vazia = 0, só a raiz = 1. */
    public int altura() {
        return altura(raiz);
    }

    private int altura(No<T> no) {
        if (no == null) return 0;
        return 1 + Math.max(altura(no.esquerda), altura(no.direita));
    }

    // ------------------------------------------------------------------
    // IMPRESSÃO VISUAL (árvore deitada: raiz à esquerda, direita em cima)
    // ------------------------------------------------------------------

    public void imprimir() {
        if (raiz == null) {
            System.out.println("  (árvore vazia)");
            return;
        }
        imprimir(raiz, 0);
    }

    private void imprimir(No<T> no, int nivel) {
        if (no == null) return;
        imprimir(no.direita, nivel + 1);
        System.out.println("  " + "      ".repeat(nivel) + no.valor);
        imprimir(no.esquerda, nivel + 1);
    }
}
