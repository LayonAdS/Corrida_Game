import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Carro carro = new Carro();
            Jogador jogador = new Jogador("Lucas", carro);

            Pista pista = new Pista(750); // Largura da pista
            pista.adicionarObstaculo(new Obstaculo(200, 60));
            pista.adicionarObstaculo(new Obstaculo(400, 100));
            pista.adicionarObstaculo(new Obstaculo(600, 140));

            JFrame frame = new JFrame("Jogo de Corrida 2D");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new JogoPainel(jogador, pista));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

