public class Node {
    private int info;
    private Node esquerda;
    private Node direita;

    public Node(int valor) {
        this.info = valor;
        this.esquerda = null;
        this.direita = null;
    }

    public int obterInfo() {
        return info;
    }

    public void definirInfo(int valor) {
        this.info = valor;
    }

    public Node obterEsquerda() {
        return esquerda;
    }

    public void definirEsquerda(Node novo) {
        this.esquerda = novo;
    }

    public Node obterDireita() {
        return direita;
    }

    public void definirDireita(Node novo) {
        this.direita = novo;
    }
}