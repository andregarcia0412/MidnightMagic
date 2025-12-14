package elements;

import system.Input;
import util.Vector2;

import java.awt.*;


public class Bola extends Elemento {
    private int speed = 1;
    private Input input;
    private int GRAVITY = 1;
    private int min_velY = 0;
    private int max_velY = 0;
    private int min_velX = 0;
    private int max_velX = 0;
    private float velX;
    private float velY;



    public Bola(int x, int y, int width, int height, Input input) {
        super(x, y, width, height);
        this.input = input;
        setVelX(0.0f);
        setVelY(0);
        setMaxVelX(16);
        setMaxVelY(40);
        setMinVelX(-16);
        setMinVelY(-40);

        setAtivo(true);
    }

    @Override
    public void atualiza() {
        addVelY(GRAVITY);

        if(getVelY() > getMaxVelY()){
            setVelY(getMaxVelY());
        }
        if(getVelY() < getMinVelY()){
            setVelY(getMinVelY());
        }
        if(getVelX() > getMaxVelX()){
            setVelX(getMaxVelX());
        }
        if(getVelX() < getMinVelX()){
            setVelX(getMinVelX());
        }

        this.setPx(this.getPx() + getVelX());
        this.setPy(this.getPy() + getVelY());

//        if (this.input.isShooterCharging()) {
//            addVelY(-5);
//        }
    }

    @Override
    public void desenha(Graphics2D g){
        g.setColor(Color.WHITE);
        g.fillOval(getPx(), getPy(), getLargura(), getAltura());
    }

    public int getMaxVelX() {
        return max_velX;
    }

    public void setMaxVelX(int max_velX) {
        this.max_velX = max_velX;
    }

    public int getMinVelX() {
        return min_velX;
    }

    public void setMinVelX(int min_velX) {
        this.min_velX = min_velX;
    }

    public int getMaxVelY() {
        return max_velY;
    }

    public void setMaxVelY(int max_velY) {
        this.max_velY = max_velY;
    }

    public int getMinVelY() {
        return min_velY;
    }

    public void setMinVelY(int min_velY) {
        this.min_velY = min_velY;
    }

    public void addVelX(float quantidade){
        velX += quantidade;
    }

    public void addVelY(float quantidade){
        velY += quantidade;
    }

    public float getVelX() {
        return velX;
    }

    public float getVelY() {
        return velY;
    }

    public void setVelX(float velX) {
        this.velX = velX;
    }

    public void setVelY(float velY) {
        this.velY = velY;
    }

    public void quicar(Vector2 normal, float quicacidade){
        float vx = this.getVelX();
        float vy = this.getVelY();

        float dotProduct = (vx * normal.getX()) + (vy * normal.getY());

        //R = V - 2 * (V * N) * N
        float rx = vx - 2 * dotProduct * normal.getX();
        float ry = vy - 2 * dotProduct * normal.getY();

        this.setVelX(rx * quicacidade);
        this.setVelY(ry * quicacidade);
    }
}
