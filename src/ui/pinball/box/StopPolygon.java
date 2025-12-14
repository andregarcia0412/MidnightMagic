package ui.pinball.box;

import elements.Elemento;

import java.awt.*;

public class StopPolygon extends PinballPolygon{
    private final Color color;

    public StopPolygon(int[] posx, int[] posy, Color color) {
        super(posx, posy,color);
        this.color = color;
    }

    @Override
    public void desenha(Graphics2D g){
        g.setColor(color);
        g.fillPolygon(getPolygon());
    }

}
