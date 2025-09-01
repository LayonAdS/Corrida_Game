public class Pontuacao {
    private int pontos;

    public Pontuacao() {
        this.pontos = 0;
    }

    public void adicionarPontos(int valor) {
        pontos += valor;
    }

    public void perderPontos(int valor) {
        pontos = Math.max(pontos - valor, 0);
    }

    public int getPontos() {
        return pontos;
    }
}
