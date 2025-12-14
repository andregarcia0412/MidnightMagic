package ui.menu;

import system.Jogo;
import ui.CenarioPadrao;
import util.Util;

import java.awt.Graphics2D;

public class InicioCenario extends CenarioPadrao {

    public InicioCenario(int largura, int altura) {
        super(largura, altura);
    }

    private Menu menuModo;

    @Override
    public void carregar() {

        menuModo = new Menu("Midnight Magic");
        menuModo.addOpcoes("Jogar");

        Util.centraliza(menuModo, largura, altura);

        menuModo.setPy(menuModo.getPy() + 20);

        menuModo.setSelecionado(true);
        menuModo.setAtivo(true);
    }

    @Override
    public void descarregar() {
    }

    @Override
    public void atualizar() {
        if (Jogo.controleTecla[Jogo.Tecla.CIMA.ordinal()] || Jogo.controleTecla[Jogo.Tecla.BAIXO.ordinal()]) {
            if (menuModo.isSelecionado()) {
                menuModo.setSelecionado(false);

            } else {
                menuModo.setSelecionado(true);
            }

        } else if (Jogo.controleTecla[Jogo.Tecla.ESQUERDA.ordinal()] || Jogo.controleTecla[Jogo.Tecla.DIREITA.ordinal()]) {

            boolean esqueda = Jogo.controleTecla[Jogo.Tecla.ESQUERDA.ordinal()];
            menuModo.trocaOpcao(esqueda);

        }

        Jogo.liberaTeclas();
    }

    @Override
    public void desenhar(Graphics2D g) {
        menuModo.desenha(g);
    }

}