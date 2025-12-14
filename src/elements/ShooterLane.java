package elements;

import system.Input;
import util.Util;
import util.Vector2;

import java.awt.*;

public class ShooterLane extends Elemento{
    private int speed = 5;
    private Input input;
    private float velY;
    private int width, height;
    private int max_charge, min_charge;



    public ShooterLane(int x, int y, int width, int height, Input input) {
        super(x, y, width, height);
        this.input = input;
        this.width = width;
        setLargura(width);
        setAltura(height);
        this.height = height;
        setVelY(0);

        max_charge = getPy() + 200;
        min_charge = getPy();

        setAtivo(true);
    }

    @Override
    public void atualiza() {
        if (this.input.isShooterCharging()) {
            if (getPy() < max_charge) {
                setPy(getPy() + speed);
            } else {
                setPy(max_charge);
            }
        } else {
            if (getPy() > min_charge) {
                setPy(getPy() - speed * 3);
            } else {
                setPy(min_charge);
            }
        }
    }

    public boolean colide(Elemento o){
        return Util.colide(this, o);
    }

    @Override
    public void desenha(Graphics2D g){
        g.setColor(Color.WHITE);
        g.fillRect(getPx() +13,getPy(),getLargura() - 25,getAltura());
        g.fillRect(getPx(),getPy(),getLargura(),20);
        g.fillRect(getPx(),getPy() + 50,getLargura(),20);
        g.fillRect(getPx(),getPy() + 100,getLargura(),20);
        g.fillRect(getPx(),getPy() + 150,getLargura(),20);
        g.fillRect(getPx(),getPy() + 200,getLargura(),20);
        g.fillRect(getPx(),getPy() + 250,getLargura(),20);
        g.fillRect(getPx(),getPy() + 300,getLargura(),20);
    }

    public float getVelY() {
        return velY;
    }

    public void setVelY(float velY) {
        this.velY = velY;
    }

    public int getMax_charge() {
        return max_charge;
    }

    public int getMin_charge() {
        return min_charge;
    }

    public void setMax_charge(int max_charge) {
        this.max_charge = max_charge;
    }

    public void setMin_charge(int min_charge) {
        this.min_charge = min_charge;
    }
}
