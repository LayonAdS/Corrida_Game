public class Obstaculo {
    private int posicaoX;
    private int posicaoY;

    public Obstaculo(int posicaoX, int posicaoY) {
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
    }

    public boolean verificarColisao(Carro carro) {
        return Math.abs(carro.getPosicaoX() - posicaoX) < 40 &&
               Math.abs(carro.getPosicaoY() - posicaoY) < 40;
    }

    public int getPosicaoX() {
        return posicaoX;
    }

    public int getPosicaoY() {
        return posicaoY;
    }
}
