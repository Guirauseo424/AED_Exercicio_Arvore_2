public class ArvoreBinariaDeBusca {

    No raiz; // A raiz da árvore

    public ArvoreBinariaDeBusca() {
        this.raiz = null;
    }

    /**
     * Método público para iniciar o percurso Em Ordem.
     *
     */
    public void percorrerEmOrdem() {
        System.out.println("Percurso Em Ordem (da árvore da imagem):");
        percorrerEmOrdemRecursivo(this.raiz);
        System.out.println(); // Pular linha no final
    }

    /**
     * Método privado recursivo para o percurso Em Ordem:
     * Visita: Esquerda, Raiz, Direita.
     */
    private void percorrerEmOrdemRecursivo(No noAtual) {
        if (noAtual != null) {
            // 1. Visita a subárvore esquerda
            percorrerEmOrdemRecursivo(noAtual.esquerda);

            // 2. Visita (imprime) a Raiz (o nó atual)
            System.out.print(noAtual.valor + " ");

            // 3. Visita a subárvore direita
            percorrerEmOrdemRecursivo(noAtual.direita);
        }
    }

    // --- NOVO MÉTODO PARA IMPRIMIR A ÁRVORE ---

    /**
     * Método público para iniciar a impressão visual da árvore.
     */
    public void imprimirArvoreVisual() {
        System.out.println("\n--- Estrutura da Árvore (vista de lado) ---");
        imprimirArvoreRecursivo(this.raiz, 0);
        System.out.println("------------------------------------------");
    }

    /**
     * Método privado recursivo para imprimir a árvore.
     * Usa um percurso (Direita, Raiz, Esquerda) para imprimir
     * a árvore de forma que a raiz fique à esquerda e os galhos
     * cresçam para a direita.
     *
     * @param noAtual O nó que estamos visitando.
     * @param nivel A profundidade (nível) do nó, usada para indentação.
     */
    private void imprimirArvoreRecursivo(No noAtual, int nivel) {
        // Caso base: se o nó for nulo, não faz nada.
        if (noAtual == null) {
            return;
        }

        // 1. Visita o filho da DIREITA primeiro (será impresso no topo)
        imprimirArvoreRecursivo(noAtual.direita, nivel + 1);

        // 2. Imprime o nó atual
        // Cria a indentação (espaçamento) com base no nível
        for (int i = 0; i < nivel; i++) {
            System.out.print("    "); // 4 espaços por nível
        }
        // Imprime o valor do nó
        System.out.println("-> " + noAtual.valor);

        // 3. Visita o filho da ESQUERDA (será impresso embaixo)
        imprimirArvoreRecursivo(noAtual.esquerda, nivel + 1);
    }
}