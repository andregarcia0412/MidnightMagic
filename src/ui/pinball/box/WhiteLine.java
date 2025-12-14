package ui.pinball.box;

import elements.Elemento;
import util.Util;

import java.awt.*;

public class WhiteLine extends PinballPolygon{

    public WhiteLine(int[] posx, int[] posy, Color color) {
        super(posx, posy, color);
        this.setBorderColor(color);
    }

    @Override
    public void desenha(Graphics2D g){
        g.setColor(Color.WHITE); // FORÇA a cor branca diretamente
        g.fillPolygon(getPolygon());
    }
}
