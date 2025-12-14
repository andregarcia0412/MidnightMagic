package elements;

import util.Util;
import util.Vector2;

import java.awt.*;
import java.awt.geom.Line2D;

public class Bumper extends Elemento
{
    Color primary_color = new Color(120, 0, 92);
    Color secondary_color;
    int diametro;
    float bump_force;
    public Bumper(int posX, int posY, int diametro, Color secondary_color, float bump_force){
        setPx(posX);
        setPy(posY);
        setLargura(diametro);
        this.diametro = diametro;
        this.bump_force = bump_force;
        this.secondary_color = secondary_color;
    }

    public void setBump_force(float bump_force) {
        this.bump_force = bump_force;
    }

    public float getBump_force() {
        return bump_force;
    }

    public void setDiametro(int diametro) {
        this.diametro = diametro;
    }

    public int getDiametro() {
        return diametro;
    }

    @Override
    public void desenha(Graphics2D g){
        g.setColor(primary_color);
        g.fillOval(getPx(), getPy(), getLargura(), getLargura());
        g.setColor(secondary_color);
        g.fillOval(getPx() + getLargura()/4, getPy() + getLargura()/4, getLargura()/2, getLargura()/2);
    }

    public boolean colide(Elemento o){

        float raio_bola = o.getLargura() / 2.0f;
        float cx = o.getMovPx() + o.getLargura() / 2.0f;
        float cy = o.getMovPy() + o.getAltura() / 2.0f;

        float raio_bumper = this.getDiametro() / 2.0f;
        float centro_bumperX = this.getMovPx() + raio_bumper;
        float centro_bumperY = this.getMovPy() + raio_bumper;

        float dx = centro_bumperX - cx;
        float dy = centro_bumperY - cy;

        float soma_raios = raio_bola + raio_bumper;

        double distancia = Math.sqrt(dx * dx + dy * dy);

        return distancia <= soma_raios;
    }

    public Vector2 getNormal(Bola bola) {
        float bolaX = bola.getMovPx() + bola.getLargura() / 2.0f;
        float bolaY = bola.getMovPy() + bola.getAltura() / 2.0f;

        float bumperX = this.getMovPx() + this.getLargura() / 2.0f;
        float bumperY = this.getMovPy() + this.getAltura() / 2.0f;

        float nx = bolaX - bumperX;
        float ny = bolaY - bumperY;

        float length = (float) Math.sqrt(nx * nx + ny * ny);

        if (length != 0) {
            return new Vector2(nx / length, ny / length);
        } else {
            return new Vector2(0, -1);
        }
    }

}
