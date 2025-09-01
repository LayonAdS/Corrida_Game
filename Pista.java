import java.util.ArrayList;
import java.util.List;

public class Pista {
    private int comprimento;
    private List<Obstaculo> obstaculos;

    public Pista(int comprimento) {
        this.comprimento = comprimento;
        this.obstaculos = new ArrayList<>();
    }

    public void adicionarObstaculo(Obstaculo o) {
        obstaculos.add(o);
    }

    public boolean verificarObstaculo(Carro carro) {
        for (Obstaculo o : obstaculos) {
            if (o.verificarColisao(carro)) {
                System.out.println("Colisão com obstáculo em (" + o.getPosicaoX() + ", " + o.getPosicaoY() + ")");
                return true;
            }
        }
        return false;
    }

    public boolean chegouAoFim(Carro carro) {
        return carro.getPosicaoX() >= comprimento;
    }

    public List<Obstaculo> getObstaculos() {
        return obstaculos;
    }
}
