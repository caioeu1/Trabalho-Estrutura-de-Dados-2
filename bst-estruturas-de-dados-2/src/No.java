/**
 * Nó da Árvore Binária de Busca.
 *
 * Usamos Generics (<T extends Comparable<T>>) para que a árvore funcione com
 * qualquer tipo que saiba se comparar: Integer, String, etc.
 */
public class No<T extends Comparable<T>> {
    T valor;          // dado armazenado no nó
    No<T> esquerda;   // subárvore com valores MENORES que este nó
    No<T> direita;    // subárvore com valores MAIORES que este nó

    public No(T valor) {
        this.valor = valor;
        this.esquerda = null;
        this.direita = null;
    }
}
