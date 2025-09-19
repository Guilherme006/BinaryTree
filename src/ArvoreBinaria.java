public class ArvoreBinaria {

    private Node raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    public void percorrerPreOrdem() {
        System.out.print("[ ");
        percorrerPreOrdem(raiz);
        System.out.println("]");
    }

    public void percorrerInOrdem() {
        System.out.print("[ ");
        percorrerInOrdem(raiz);
        System.out.println("]");
    }

    public void percorrerPosOrdem() {
        System.out.print("[ ");
        percorrerPosOrdem(raiz);
        System.out.println("]");
    }

    public void removerMaior() {
        raiz = removerMaior(raiz);
    }

    public void removerMenor() {
        raiz = removerMenor(raiz);
    }

    public void removerElemento(int valor) {
        raiz = removerElemento(raiz, valor);
    }

    public boolean existe(int valor) {
        Node atual = raiz;
        while (atual != null) {
            if (valor == atual.obterInfo()) return true;
            if (valor < atual.obterInfo()) atual = atual.obterEsquerda();
            else atual = atual.obterDireita();
        }
        return false;
    }

    private void percorrerPreOrdem(Node noAtual) {
        if (noAtual == null) return;
        System.out.print(noAtual.obterInfo() + " ");
        percorrerPreOrdem(noAtual.obterEsquerda());
        percorrerPreOrdem(noAtual.obterDireita());
    }

    private void percorrerInOrdem(Node noAtual) {
        if (noAtual == null) return;
        percorrerInOrdem(noAtual.obterEsquerda());
        System.out.print(noAtual.obterInfo() + " ");
        percorrerInOrdem(noAtual.obterDireita());
    }

    private void percorrerPosOrdem(Node noAtual) {
        if (noAtual == null) return;
        percorrerPosOrdem(noAtual.obterEsquerda());
        percorrerPosOrdem(noAtual.obterDireita());
        System.out.print(noAtual.obterInfo() + " ");
    }

    private Node removerMaior(Node noAtual) {
        if (noAtual == null) return null;

        if (noAtual.obterDireita() == null) {
            return noAtual.obterEsquerda();
        }

        noAtual.definirDireita(removerMaior(noAtual.obterDireita()));
        return noAtual;
    }

    private Node removerMenor(Node noAtual) {
        if (noAtual == null) return null;

        if (noAtual.obterEsquerda() == null) {
            return noAtual.obterDireita();
        }

        noAtual.definirEsquerda(removerMenor(noAtual.obterEsquerda()));
        return noAtual;
    }

    private Node inserirRecursivo(Node noAtual, int valor) {

        if (noAtual == null) {
            return new Node(valor);
        }

        if (valor < noAtual.obterInfo()) {
            noAtual.definirEsquerda(inserirRecursivo(noAtual.obterEsquerda(), valor));
        } else if (valor > noAtual.obterInfo()) {
            noAtual.definirDireita(inserirRecursivo(noAtual.obterDireita(), valor));
        }

        return noAtual;
    }

    private Node removerElemento(Node noAtual, int valor) {

        if (noAtual == null) return null;

        if (valor < noAtual.obterInfo()) {
            noAtual.definirEsquerda(removerElemento(noAtual.obterEsquerda(), valor));
        } else if (valor > noAtual.obterInfo()) {
            noAtual.definirDireita(removerElemento(noAtual.obterDireita(), valor));
        } else {
            if (noAtual.obterEsquerda() == null && noAtual.obterDireita() == null) {
                return null;
            } else if (noAtual.obterEsquerda() == null) {
                return noAtual.obterDireita();
            } else if (noAtual.obterDireita() == null) {
                return noAtual.obterEsquerda();
            } else {
                Node sucessor = noAtual.obterDireita();

                while (sucessor.obterEsquerda() != null) {
                    sucessor = sucessor.obterEsquerda();
                }

                noAtual.definirInfo(sucessor.obterInfo());
                noAtual.definirDireita(removerElemento(noAtual.obterDireita(), sucessor.obterInfo()));
            }
        }
        return noAtual;
    }
}