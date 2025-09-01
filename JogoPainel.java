import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JogoPainel extends JPanel implements KeyListener, ActionListener {
    private Jogador jogador;
    private Pista pista;
    private Timer timer;

    private final int LARGURA_JANELA = 800;
    private final int ALTURA_JANELA = 200;
    private final int TAM_CARRO = 40;
    private final int TAM_OBSTACULO = 40;

    public JogoPainel(Jogador jogador, Pista pista) {
        this.jogador = jogador;
        this.pista = pista;

        setPreferredSize(new Dimension(LARGURA_JANELA, ALTURA_JANELA));
        setBackground(Color.WHITE);
        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(100, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Desenha a pista
        g.setColor(Color.GRAY);
        g.fillRect(0, ALTURA_JANELA / 2 - 40, LARGURA_JANELA, 80);

        // Obstáculos
        g.setColor(Color.RED);
        for (Obstaculo o : pista.getObstaculos()) {
            g.fillRect(o.getPosicaoX(), o.getPosicaoY(), TAM_OBSTACULO, 40);
        }

        // Carro
        g.setColor(Color.BLUE);
        g.fillRect(jogador.getCarro().getPosicaoX(), jogador.getCarro().getPosicaoY(), TAM_CARRO, 40);

        // Pontuação
        g.setColor(Color.BLACK);
        g.drawString("Pontuação: " + jogador.getPontuacao().getPontos(), 10, 20);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Carro carro = jogador.getCarro();

        switch (e.getKeyCode()) {
            case KeyEvent.VK_RIGHT:
                carro.mover();
                break;
            case KeyEvent.VK_LEFT:
                carro.moverParaTras();
                break;
            case KeyEvent.VK_UP:
                carro.subir();
                break;
            case KeyEvent.VK_DOWN:
                carro.descer();
                break;
        }

        if (pista.verificarObstaculo(carro)) {
            jogador.bater();
        } else {
            jogador.ganharPontos(2);
        }

        if (pista.chegouAoFim(carro)) {
            JOptionPane.showMessageDialog(this,
                "Você chegou ao fim da pista!\nPontuação final: " + jogador.getPontuacao().getPontos());
            System.exit(0);
        }

        repaint();
    }

    // Métodos obrigatórios
    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    @Override
    public void actionPerformed(ActionEvent e) {
        repaint();
    }
}
