public class Main {
    public static void main(String[] args) {

        // Cria a instância da árvore
        ArvoreBinariaDeBusca arvore = new ArvoreBinariaDeBusca();

        // --- Construção Manual da Árvore da Imagem ---
        // Sequência do RA: 2402131

        // 1. Criar todos os nós
        No raiz = new No(2);
        No no0 = new No(0);
        No no4 = new No(4);
        No no2_filho = new No(2); // O 2 que é filho do 4
        No no1_filho_de_2 = new No(1); // O 1 que é filho do 2
        No no3 = new No(3);
        No no1_filho_de_3 = new No(1); // O 1 que é filho do 3

        // 2. Ligar os nós exatamente como no diagrama

        // A raiz é 2
        arvore.raiz = raiz;

        // Filhos da raiz (2)
        raiz.esquerda = no0;
        raiz.direita = no4;

        // Filhos do 4
        no4.esquerda = no2_filho;
        // no4.direita é null

        // Filhos do 2 (que é filho do 4)
        no2_filho.esquerda = no1_filho_de_2;
        no2_filho.direita = no3;

        // Filhos do 3
        // no3.esquerda é null
        no3.direita = no1_filho_de_3;

        // --- Fim da Construção Manual ---

        // 3. Exibe os elementos em percurso Em Ordem
        arvore.percorrerEmOrdem();

        // 4. Exibe a estrutura visual da árvore
        arvore.imprimirArvoreVisual();
    }
}