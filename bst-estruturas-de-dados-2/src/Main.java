/**
 * Demonstração da Árvore Binária de Busca.
 * Roteiro: (1) pior caso, (2) caso equilibrado, (3) busca, (4) percursos,
 *          (5) remoção nos 3 casos, (6) casos de borda, (7) Strings (Generics).'   '
 */
public class Main {

    public static void main(String[] args) {

        titulo("1) PIOR CASO: inserindo valores já ordenados");
        ArvoreBST<Integer> degenerada = new ArvoreBST<>();
        for (int v : new int[]{10, 20, 30, 40, 50}) degenerada.inserir(v);
        degenerada.imprimir();
        System.out.println("Altura: " + degenerada.altura() + " (virou uma lista ligada! busca = O(n))");

        titulo("2) CASO EQUILIBRADO: inserindo 30, 20, 40, 10, 25, 35, 50");
        ArvoreBST<Integer> arvore = new ArvoreBST<>();
        for (int v : new int[]{30, 20, 40, 10, 25, 35, 50}) arvore.inserir(v);
        arvore.imprimir();
        System.out.println("Altura: " + arvore.altura() + " para " + arvore.tamanho()
                + " elementos (busca = O(log n))");

        titulo("3) BUSCA");
        System.out.println("Contém 25? " + arvore.contem(25));
        System.out.println("Contém 99? " + arvore.contem(99));
        System.out.println("Mínimo: " + arvore.minimo() + " | Máximo: " + arvore.maximo());

        titulo("4) PERCURSOS");
        System.out.println("Pré-ordem : " + arvore.preOrdem());
        System.out.println("Em-ordem  : " + arvore.emOrdem() + "  <- ordenado!");
        System.out.println("Pós-ordem : " + arvore.posOrdem());

        titulo("5) REMOÇÃO");
        System.out.println(">> Caso 1: remover FOLHA (10)");
        arvore.remover(10);
        arvore.imprimir();

        System.out.println("\n>> Caso 2: remover nó com UM filho (20, que agora só tem o 25)");
        arvore.remover(20);
        arvore.imprimir();

        System.out.println("\n>> Caso 3: remover nó com DOIS filhos (30, a raiz)");
        System.out.println("   Sucessor in-order = menor da direita = 35");
        arvore.remover(30);
        arvore.imprimir();
        System.out.println("Em-ordem continua ordenado: " + arvore.emOrdem());

        titulo("6) CASOS DE BORDA");
        ArvoreBST<Integer> vazia = new ArvoreBST<>();
        System.out.println("Árvore vazia -> buscar 5: " + vazia.contem(5));
        System.out.println("Árvore vazia -> remover 5: " + vazia.remover(5));
        System.out.println("Árvore vazia -> mínimo: " + vazia.minimo());
        System.out.println("Remover valor inexistente (99): " + arvore.remover(99));
        System.out.println("Inserir duplicata (40): " + arvore.inserir(40) + " (ignorada)");
        System.out.println("Tamanho final: " + arvore.tamanho());

        titulo("7) GENERICS: a mesma árvore com Strings");
        ArvoreBST<String> nomes = new ArvoreBST<>();
        for (String n : new String[]{"Marina", "Bruno", "Zeca", "Ana", "Carlos"}) nomes.inserir(n);
        System.out.println("Em-ordem (alfabética): " + nomes.emOrdem());
    }

    private static void titulo(String texto) {
        System.out.println("\n==================================================");
        System.out.println(texto);
        System.out.println("==================================================");
    }
}
