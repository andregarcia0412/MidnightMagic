package elements;

import system.Input;
import util.Util;
import util.Vector2;

import java.awt.*;

import java.awt.geom.Line2D;

public class Flipper extends Elemento {
    private final double angulo_maximo = -45.0;
    private final double velocidade_rot = 3.0f;
    private double angulo_inicial = 0.0;

    private Input input;

    private Polygon polygon;
    private int[] pX;
    private int[] pY;

    private int[] originalX;
    private int[] originalY;

    private double anguloAtual = 0.0;
    private int pivoX;
    private int pivoY;

    private boolean direita;

    public Flipper(int[] posx, int[] posy, Input input, boolean direita, double ang_inicial) {

        this.direita = direita;

        this.input = input;

        this.originalX = posx.clone();
        this.originalY = posy.clone();

        this.pivoX = posx[0];
        this.pivoY = posy[0];

        this.angulo_inicial = ang_inicial;

        this.pX = posx;
        this.pY = posy;
        this.polygon = new Polygon(posx, posy, posx.length);

        Rectangle bounds = polygon.getBounds();
        super.setPx(bounds.x);
        super.setPy(bounds.y);

        super.setLargura(bounds.width);
        super.setAltura(bounds.height);

        setAtivo(true);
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

        double velX = o.getVelX();
        double velY = o.getVelY();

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

        return false;
    }

    @Override
    public void atualiza() {
        double anguloAlvo = 0;
        if(this.direita){
            anguloAlvo = -angulo_inicial;
        }
        else{
            anguloAlvo = angulo_inicial;
        }

        if (this.direita){
            if (this.input.isRightFlipperActive() || this.input.isShooterCharging()) {
                anguloAlvo = -angulo_maximo;
            }
        }
        else if (!this.direita){
            if (this.input.isLeftFlipperActive() || this.input.isShooterCharging()) {
                anguloAlvo = angulo_maximo;
            }
        }
        else {
            anguloAlvo = 0.0;
        }

        if (anguloAtual < anguloAlvo) {
            anguloAtual += velocidade_rot;
            if (anguloAtual > anguloAlvo) anguloAtual = anguloAlvo;
        } else if (anguloAtual > anguloAlvo) {
            anguloAtual -= velocidade_rot;
            if (anguloAtual < anguloAlvo) anguloAtual = anguloAlvo;
        }

        atualizarRotacao();
    }

    private void atualizarRotacao() {
        double radianos = Math.toRadians(anguloAtual);
        double cos = Math.cos(radianos);
        double sin = Math.sin(radianos);

        for (int i = 0; i < originalX.length; i++) {
            int dx = originalX[i] - pivoX;
            int dy = originalY[i] - pivoY;

            // Transformacao Linear de rotacao
            int novoX = (int) (dx * cos - dy * sin) + pivoX;
            int novoY = (int) (dx * sin + dy * cos) + pivoY;

            pX[i] = novoX;
            pY[i] = novoY;
        }

        this.polygon = new Polygon(pX, pY, pX.length);

        Rectangle bounds = this.polygon.getBounds();
        super.setPx(bounds.x);
        super.setPy(bounds.y);
        super.setLargura(bounds.width);
        super.setAltura(bounds.height);
    }
    @Override
    public void desenha(Graphics2D g){
        g.setColor(new Color(186, 184, 184));
        g.fillPolygon(this.polygon);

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
