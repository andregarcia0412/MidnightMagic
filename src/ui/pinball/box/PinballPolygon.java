package ui.pinball.box;

import elements.Bola;
import elements.Elemento;
import util.Util;
import util.Vector2;

import java.awt.*;
import java.awt.geom.Line2D;
import java.util.Timer;

public class PinballPolygon extends Elemento {

    private Polygon polygon;
    private Color borderColor;
    private int[] pX;
    private int[] pY;

    public PinballPolygon(int[] posx, int[] posy, Color color) {
        this.pX = posx;
        this.pY = posy;
        this.polygon = new Polygon(posx, posy, posx.length);
        this.borderColor = color;

        Rectangle bounds = polygon.getBounds();
        super.setPx(bounds.x);
        super.setPy(bounds.y);

        super.setLargura(bounds.width);
        super.setAltura(bounds.height);

        super.setAtivo(true);
    }

    @Override
    public void desenha(Graphics2D g){
        g.setColor(borderColor);
        g.fillPolygon(polygon);
    }

    public boolean colide(Elemento o){
        if(!Util.colide(this, o)){
            return false;
        }

        float cx = o.getMovPx() + o.getLargura() / 2.0f;
        float cy = o.getMovPy() + o.getAltura() / 2.0f;

        if(polygon.contains(cx, cy)){
            return true;
        }

        if(o instanceof Bola){
            Bola bola = (Bola) o;

            double velX = bola.getVelX();
            double velY = bola.getVelY();

            double antCx = cx - velX;
            double antCy = cy - velY;
            Line2D trajetoriaBola = new Line2D.Double(antCx, antCy, cx, cy);
            int numPontos = pX.length;
            for (int i = 0; i < numPontos; i++) {
                int proximo = (i + 1) % numPontos;

                Line2D arestaPoligono = new Line2D.Double(pX[i], pY[i], pX[proximo], pY[proximo]);
                if (arestaPoligono.intersectsLine(trajetoriaBola)) {
                    return true;
                }
            }
        }

        return false;
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
    }

    public int[] getpX() {
        return pX;
    }

    public void setpX(int pX) {
        this.pX = new int[]{pX};
    }

    public int[] getpY() {
        return pY;
    }

    public void setpY(int[] pY) {
        this.pY = pY;
    }

    public Polygon getPolygon() {
        return polygon;
    }

    public void setPolygon(Polygon polygon) {
        this.polygon = polygon;
    }


    public void draw(Graphics2D g) {
        desenha(g);

        Graphics2D g2d = (Graphics2D) g;

        g.setColor(borderColor);

        g2d.fillPolygon(pX, pY, pX.length);
    }

    public Vector2 getNormal(Bola bola) {
        float bx = bola.getMovPx() + bola.getLargura() / 2.0f;
        float by = bola.getMovPy() + bola.getAltura() / 2.0f;

        double menorDistancia = Double.MAX_VALUE;
        Vector2 melhorNormal = new Vector2(0, -1);

        for (int i = 0; i < pX.length; i++) {
            int x1 = pX[i];
            int y1 = pY[i];
            int x2 = pX[(i + 1) % pX.length];
            int y2 = pY[(i + 1) % pY.length];

            float bordaX = x2 - x1;
            float bordaY = y2 - y1;

            float distanciaXBola = bx - x1;
            float distanciaYBola = by - y1;

            float lengthSq = bordaX * bordaX + bordaY * bordaY;
            float t = (distanciaXBola * bordaX + distanciaYBola * bordaY) / lengthSq;

            t = Math.max(0, Math.min(1, t));

            float closestX = x1 + t * bordaX;
            float closestY = y1 + t * bordaY;

            double distSq = Math.pow(bx - closestX, 2) + Math.pow(by - closestY, 2);

            if (distSq < menorDistancia) {
                menorDistancia = distSq;

                float nx = -bordaY;
                float ny = bordaX;

                float dot = nx * (bx - closestX) + ny * (by - closestY);

                if (dot < 0) {
                    nx = -nx;
                    ny = -ny;
                }

                float length = (float) Math.sqrt(nx * nx + ny * ny);
                if (length != 0) {
                    melhorNormal = new Vector2(nx / length, ny / length);
                }
            }
        }
        return melhorNormal;
    }
}
