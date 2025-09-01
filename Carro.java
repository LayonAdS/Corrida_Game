public class Carro {
    private int velocidade;
    private int posicaoX;
    private int posicaoY;

    public Carro() {
        this.velocidade = 10;
        this.posicaoX = 0;
        this.posicaoY = 90; // Meio da pista
    }

    public void mover() {
        posicaoX += velocidade;
    }

    public void moverParaTras() {
        posicaoX = Math.max(0, posicaoX - velocidade);
    }

    public void subir() {
        posicaoY = Math.max(0, posicaoY - 20);
    }

    public void descer() {
        posicaoY = Math.min(160, posicaoY + 20);
    }

    public int getPosicaoX() {
        return posicaoX;
    }

    public int getPosicaoY() {
        return posicaoY;
    }

    public int getVelocidade() {
        return velocidade;
    }
}
