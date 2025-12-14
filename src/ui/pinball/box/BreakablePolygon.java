package ui.pinball.box;

import elements.Elemento;

import java.awt.*;

;

public class BreakablePolygon extends PinballPolygon {

    public BreakablePolygon(int[] posx, int[] posy, Color color) {
        super(posx, posy, color);
        this.setBorderColor(color);
    }

    @Override
    public boolean colide(Elemento o){
        boolean colidiu = super.colide(o);

        if(colidiu){
            selfDestruct();
        }

        return colidiu;
    }

    public void selfDestruct(){
        this.setAtivo(false);
    }
}
