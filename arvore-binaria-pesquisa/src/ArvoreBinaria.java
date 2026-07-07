public class ArvoreBinaria {

    No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No atual, int valor) {
        // encontrou uma posicao vazia
        if (atual == null) {
            return new No(valor);
        }

        // vai para a esquerda
        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        }

        // vai para a direita
        else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        }

        // se for igual, não faz nada
        return atual;
    }


    // verifica se o elemento existe
    public boolean buscar (int valorBusca) {
        return buscarRecursivo(raiz, valorBusca);
    }

    private boolean buscarRecursivo (No noAtual, int valorBusca) {
        // se não econtrar o filho
        if (noAtual == null) {
            return false;
        }

        // apenas para verificar
        System.out.println("Valor do nó atual:" + noAtual.valor);
        System.out.println("Valor da busca:" + valorBusca);

        // se encontrar o filho
        if (noAtual.valor == valorBusca) {
            return true;
        }

        // vai pra esquerda
        if (valorBusca < noAtual.valor) {
            // print para conferir
            System.out.println("Veio para esquerda");
            return buscarRecursivo(noAtual.esquerda, valorBusca);
        }
        // vai para a direita
        System.out.println("Veio para direita");
        return buscarRecursivo(noAtual.direita, valorBusca);
    }


    // metodo auxiliar a remoção
    private No menorValor(No atual) {

        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }

        return atual;
    }

    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    // remoção com 3 casos possiveis
    private No removerRecursivo(No atual, int valor) {

        // não encontrou o valor
        if (atual == null) {
            return null;
        }

        // procura na esquerda
        if (valor < atual.valor) {
            atual.esquerda = removerRecursivo(atual.esquerda, valor);
        }

        // procura na direita
        else if (valor > atual.valor) {
            atual.direita = removerRecursivo(atual.direita, valor);
        }

        // encontrou o nó
        else {
            // CASO 1 - Não possui filhos
            if (atual.esquerda == null && atual.direita == null) {
                return null;
            }

            // CASO 2 - Possui apenas filho direito
            if (atual.esquerda == null) {
                return atual.direita;
            }

            // CASO 2 - Possui apenas filho esquerdo
            if (atual.direita == null) {
                return atual.esquerda;
            }

            // CASO 3 - Possui dois filhos
            // procura o menor valor da subárvore direita
            No sucessor = menorValor(atual.direita);

            // copia o valor do sucessor
            atual.valor = sucessor.valor;

            // remove o sucessor da árvore
            atual.direita = removerRecursivo(atual.direita, sucessor.valor);
        }

        return atual;
    }
}