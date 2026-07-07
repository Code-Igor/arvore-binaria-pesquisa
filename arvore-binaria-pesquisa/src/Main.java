public class Main {
    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();

        // testes
        arvore.inserir(10);
        arvore.inserir(40);
        arvore.inserir(20);
        arvore.inserir(30);
        arvore.inserir(1);
        arvore.inserir(9);
        arvore.inserir(0);

       System.out.println(arvore.buscar(10));
       System.out.println(arvore.buscar(40));
       System.out.println(arvore.buscar(0));

       arvore.remover(1);
       arvore.remover(40);
       arvore.remover(20);
    }
}