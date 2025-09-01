public class Fase {
    private Pista pista;
    private Jogador jogador;

    public Fase(Jogador jogador, Pista pista) {
        this.jogador = jogador;
        this.pista = pista;
    }

    public void iniciar() {
        System.out.println("Corrida iniciada!");

        while (!pista.chegouAoFim(jogador.getCarro())) {
            jogador.moverCarro();

            if (pista.verificarObstaculo(jogador.getCarro())) {
                jogador.bater();
            } else {
                jogador.ganharPontos(5);
            }

            try {
                Thread.sleep(500); // espera 0.5s para simular movimento
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Fim da corrida!");
        System.out.println("Pontuação final de " + jogador.getNome() + ": " + jogador.getPontuacao().getPontos());
    }
}
