public class Jogador {
    private String nome;
    private Carro carro;
    private Pontuacao pontuacao;

    public Jogador(String nome, Carro carro) {
        this.nome = nome;
        this.carro = carro;
        this.pontuacao = new Pontuacao();
    }

    public void moverCarro() {
        carro.mover();
    }

    public void bater() {
        carro.moverParaTras(); // recua ao bater
        pontuacao.perderPontos(10);
    }

    public void ganharPontos(int pontos) {
        pontuacao.adicionarPontos(pontos);
    }

    public String getNome() {
        return nome;
    }

    public Carro getCarro() {
        return carro;
    }

    public Pontuacao getPontuacao() {
        return pontuacao;
    }
}
