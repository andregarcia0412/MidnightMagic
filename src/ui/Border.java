package ui;

import elements.Elemento;

import javax.swing.*;
import java.awt.*;

public class Border extends Elemento {
    private Color borderColor = new Color(120, 0, 92);

    public Border(int x, int y, int width, int height) {
      super(x, y, width, height);

      super.setAtivo(true);
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
    }


    @Override
    public void desenha(Graphics2D g){

        g.setColor(borderColor);

        Stroke originalStroke = g.getStroke();
        g.setStroke(new BasicStroke(60));

        g.drawRect(getPx(), getPy(), getLargura(), getAltura());
    }
}
