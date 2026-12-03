# 🌳 Árvore Binária de Busca (BST) em Java

Trabalho de **Estruturas de Dados 2** — Unipê, Centro Universitário de João Pessoa
**Professor:** Edkallenn

## 👥 Integrantes

- [Caio Lima Da Cunha Fragoso]
- [Pedro Henrique Mendes]

## 🎥 Vídeo

- [https://www.youtube.com/watch?v=l6CtAkTYzOI]

> Título do vídeo: `Trabalho de Estruturas de Dados 2 - Unipê - Prof. Edkallen - Árvores Binárias de Busca (BST) - [Caio Fragoso e Pedro Henrique Mendes]`

## 📖 Sobre o tema

Uma **Árvore Binária de Busca** é uma árvore em que cada nó tem no máximo dois filhos e obedece à regra:

- tudo na subárvore **esquerda** é **menor** que o nó;
- tudo na subárvore **direita** é **maior** que o nó.

Essa regra permite buscar, inserir e remover descartando metade da árvore a cada passo.

| Operação | Árvore balanceada | Pior caso (degenerada) |
|---|---|---|
| Busca | O(log n) | O(n) |
| Inserção | O(log n) | O(n) |
| Remoção | O(log n) | O(n) |

O pior caso acontece, por exemplo, ao inserir valores já ordenados (10, 20, 30...): a árvore vira uma lista ligada. Árvores AVL e Vermelho-Preto resolvem esse problema com balanceamento.

### O que está implementado

- Inserção (duplicatas ignoradas)
- Busca, mínimo e máximo
- Remoção com os 3 casos (folha, um filho, dois filhos via sucessor in-order)
- Percursos: pré-ordem, em-ordem e pós-ordem
- Altura e impressão visual da árvore
- **Generics** (`<T extends Comparable<T>>`): funciona com `Integer`, `String` etc.

## 📁 Estrutura

```
.
├── README.md
└── src/
    ├── No.java         # nó da árvore (valor, esquerda, direita)
    ├── ArvoreBST.java  # implementação da BST
    └── Main.java       # demonstração com todos os casos
```

## ▶️ Como compilar e executar

Requisito: **JDK 11 ou superior** (`java -version` e `javac -version` para conferir).

```bash
# 1. Clone o repositório
git clone [URL-DO-REPOSITORIO]
cd [NOME-DA-PASTA]

# 2. Compile
javac -d out src/*.java

# 3. Execute
java -cp out Main
```

Se os acentos aparecerem quebrados no Windows, rode antes `chcp 65001` no terminal.

## 🧪 O que a demonstração mostra

1. Pior caso: inserção ordenada (altura 5 para 5 elementos)
2. Caso equilibrado (altura 3 para 7 elementos)
3. Busca, mínimo e máximo
4. Os três percursos (o em-ordem sai ordenado)
5. Remoção: folha, um filho e dois filhos
6. Casos de borda: árvore vazia, valor inexistente, duplicata
7. Generics com `String`
