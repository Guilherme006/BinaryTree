import java.util.Random;

public class Main {
    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();
        Random geradorAleatorio = new Random();

        int quantidadeDeValores = 15;

        System.out.print("Valores inseridos: [ ");
        int inseridos = 0;
        while (inseridos < quantidadeDeValores) {
            int valorAleatorio = geradorAleatorio.nextInt(21) + 1;
            if (!arvore.existe(valorAleatorio)) {
                arvore.inserir(valorAleatorio);
                System.out.print(valorAleatorio + " ");
                inseridos = inseridos + 1;
            }
        }
        System.out.println("]");

        System.out.print("Pré-ordem (raiz-esquerda-direita): ");
        arvore.percorrerPreOrdem();

        System.out.print("In-ordem (esquerda-raiz-direita): ");
        arvore.percorrerInOrdem();

        System.out.print("Pós-ordem (esquerda-direita-raiz): ");
        arvore.percorrerPosOrdem();

        arvore.removerMaior();
        arvore.removerMenor();

        int valorParaRemover = geradorAleatorio.nextInt(21) + 1;
        arvore.removerElemento(valorParaRemover);

        System.out.println("Após remover maior, menor e o valor " + valorParaRemover + ":");
        System.out.print("In-ordem (esquerda-raiz-direita): ");
        arvore.percorrerInOrdem();
    }
}