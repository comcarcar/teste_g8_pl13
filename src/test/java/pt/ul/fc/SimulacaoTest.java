package pt.ul.fc;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SimulacaoTest {

    private static final double EPS = 1e-9;

    private Simulacao novaSimulacao() {
        return new Simulacao(new Bola(2.5, 7.9, 0.0, 0.0));
    }

    @Test
    void posicaoInicial() {
        Simulacao simulacao = novaSimulacao();
        Bola bola = simulacao.getBola();
        // Antes de qualquer passo, a bola está na posição inicial
        assertEquals(2.5, bola.getX(), EPS);
        assertEquals(7.9, bola.getY(), EPS);
    }

    @Test
    void ficaDentroDosLimites() {
        Simulacao simulacao = novaSimulacao();
        for (int i = 0; i < 10; i++) {
            simulacao.passo(0.05);
        }
        Bola bola = simulacao.getBola();
        assertTrue(bola.getX() >= Simulacao.RAIO, "x abaixo do limite: " + bola.getX());
        assertTrue(bola.getX() <= Simulacao.LARGURA - Simulacao.RAIO, "x acima do limite: " + bola.getX());
        assertTrue(bola.getY() >= Simulacao.RAIO, "y abaixo do limite: " + bola.getY());
        assertTrue(bola.getY() <= Simulacao.ALTURA - Simulacao.RAIO, "y acima do limite: " + bola.getY());
    }
    
    @Test
    void bolaCaiComGravidade() {
        Simulacao simulacao = novaSimulacao(); // Bola começa em y = 7.9
        
        // Avançamos alguns passos na simulação
        for (int i = 0; i < 5; i++) {
            simulacao.passo(0.05);
        }
        
        Bola bola = simulacao.getBola();
        
        // Como há gravidade para baixo (eixo y aponta para cima, logo a aceleração atrai para y menor),
        // a posição y após alguns passos TEM de ser inferior a 7.9. 
        // Com o bug, y vai subir em vez de descer, fazendo o teste falhar.
        assertTrue(bola.getY() < 7.9, "A bola devia estar a cair, mas subiu para: " + bola.getY());
    }
}
