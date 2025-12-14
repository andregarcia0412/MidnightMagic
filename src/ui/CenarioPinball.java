package ui;

import elements.*;
import elements.Elemento;
import file.management.AudioManager;
import ranking.Player;
import ranking.Ranking;
import system.Input;
import system.Jogo;
import ui.menu.Texto;
import ui.pinball.box.BreakablePolygon;
import ui.pinball.box.PinballPolygon;
import ui.pinball.box.StopPolygon;
import ui.pinball.box.WhiteLine;
import util.Vector2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CenarioPinball extends CenarioPadrao
{
    private Input input;

    private Border border;
    private PinballPolygon R_D_Triangle, L_D_Triangle, R_U_Triangle, L_U_Triangle, R_M_Line, L_M_Line, R_R_Line, L_L_Line, L_D_D_Triangle, R_D_D_Triangle, R_M_Triangle, L_M_Triangle, R_U_M_Triangle, L_U_M_Triangle;
    private WhiteLine whiteline;
    private StopPolygon stopR, stopL;
    private Bola bola;
    private BreakablePolygon destruivel1, destruivel2, destruivel3, destruivel4, destruivel5;

    private Ranking ranking = new Ranking();

    private Flipper right_flipper, right_up_flipper, left_flipper,  left_up_flipper;
    private Bumper red_bumper,blue_bumper,green_bumper;
    private ShooterLane shooter_lane;
    private String nomeJogador;
    private Texto textoPontos;
    private Texto textoVidas;

    private ArrayList<Elemento> elementos = new ArrayList<Elemento>();

    public CenarioPinball() {
        super(800, 960);
        new AudioManager(".\\src\\file\\management\\audio\\audio_inicio.wav").play();
    }

    @Override
    public void carregar() {
        //System Objects
        this.input = new Input();


        //Objetos de jogo
        this.bola = new Bola(745,750, 25,25, this.input);
        this.right_flipper = new Flipper(new int[]{530, 540, 440, 430}, new int[]{1035, 1045, 1045, 1035},this.input, true, 0.0);
        this.left_flipper = new Flipper(new int[]{290, 280, 375, 385}, new int[]{1035, 1045, 1045, 1035},this.input, false, 0.0);
        this.right_up_flipper = new Flipper(new int[]{770, 780, 710, 690}, new int[]{540, 550, 550, 540},this.input, true, 39.0);
        this.left_up_flipper = new Flipper(new int[]{30, 20, 100, 110}, new int[]{540, 550, 550, 540},this.input, false, 39.0);
        this.red_bumper = new Bumper(350,75,100,Color.RED,1.05f);
        this.blue_bumper = new Bumper(250,225,100,Color.BLUE,1.05f);
        this.green_bumper = new Bumper(450,225,100,Color.GREEN,1.05f);
        this.shooter_lane = new ShooterLane(730, 775, 45, 600, this.input);
        this.R_U_M_Triangle = new PinballPolygon(new int[]{475, 465, 530}, new int[]{425, 455, 425},new Color(120, 0, 92));
        this.L_U_M_Triangle = new PinballPolygon(new int[]{280, 345, 335}, new int[]{425, 455, 425},new Color(120, 0, 92));
        this.whiteline = new WhiteLine(new int[]{341, 339, 472, 470}, new int[]{445, 435, 435, 445}, Color.WHITE);
        this.stopR = new StopPolygon(new int[]{735, 775, 775, 735}, new int[]{255, 265, 275, 265}, new Color(179, 131, 26));
        this.stopL = new StopPolygon(new int[]{25, 65, 65, 25}, new int[]{275, 265, 255, 265}, new Color(179, 131, 26));

        this.border = new Border(0, -25, 800, 1150);
        this.R_D_Triangle = new PinballPolygon(new int[]{800, 800, 725}, new int[]{525, 755, 585},new Color(120, 0, 92));
        this.L_D_Triangle = new PinballPolygon(new int[]{0, 0, 80}, new int[]{525, 755, 585},new Color(120, 0, 92));
        this.R_U_Triangle = new PinballPolygon(new int[]{775, 775, 735}, new int[]{125, 274, 255},new Color(120, 0, 92));
        this.L_U_Triangle = new PinballPolygon(new int[]{20, 20, 65}, new int[]{125, 275, 255},new Color(120, 0, 92));
        this.R_R_Line = new PinballPolygon(new int[]{80, 80, 90, 90}, new int[]{745, 1025, 1025, 745},new Color(120, 0, 92));
        this.L_L_Line = new PinballPolygon(new int[]{720, 720, 730, 730}, new int[]{745, 1025, 1025, 745},new Color(120, 0, 92));
        this.R_M_Line = new PinballPolygon(new int[]{140, 140, 150, 150}, new int[]{745, 925, 925, 745},new Color(120, 0, 92));
        this.L_M_Line = new PinballPolygon(new int[]{660, 660, 670, 670}, new int[]{745, 925, 925, 745},new Color(120, 0, 92));
        this.L_D_D_Triangle = new PinballPolygon(new int[]{720, 730, 528, 521}, new int[]{955, 1025, 1045, 1035},new Color(120, 0, 92));
        this.R_D_D_Triangle = new PinballPolygon(new int[]{90, 80, 290, 297}, new int[]{955, 1025, 1045, 1035},new Color(120, 0, 92));
        this.L_M_Triangle = new PinballPolygon(new int[]{610, 610, 535}, new int[]{745, 925, 945},new Color(120, 0, 92));
        this.R_M_Triangle = new PinballPolygon(new int[]{200, 200, 283}, new int[]{745, 925, 945},new Color(120, 0, 92));

        this.destruivel1 = new BreakablePolygon(new int[]{210, 290, 290, 210}, new int[]{0, 0, 25, 25}, Color.RED);
        this.destruivel2 = new BreakablePolygon(new int[]{290, 370, 370, 290}, new int[]{0, 0, 25, 25}, Color.ORANGE);
        this.destruivel3 = new BreakablePolygon(new int[]{370, 450, 450, 370}, new int[]{0, 0, 25, 25}, Color.YELLOW);
        this.destruivel4 = new BreakablePolygon( new int[]{450, 530, 530, 450}, new int[]{0, 0, 25, 25}, Color.GREEN);
        this.destruivel5 = new BreakablePolygon(new int[]{530, 610, 610, 530}, new int[]{0, 0, 25, 25}, Color.BLUE);

        this.textoPontos = new Texto();
        this.textoVidas = new Texto();

        elementos.add(R_D_Triangle);
        elementos.add(L_D_Triangle);
        elementos.add(R_U_Triangle);
        elementos.add(L_U_Triangle);
        elementos.add(R_R_Line);
        elementos.add(L_L_Line);
        elementos.add(R_M_Line);
        elementos.add(L_M_Line);
        elementos.add(L_D_D_Triangle);
        elementos.add(R_D_D_Triangle);
        elementos.add(L_M_Triangle);
        elementos.add(R_M_Triangle);
        elementos.add(border);
        elementos.add(destruivel1);
        elementos.add(destruivel2);
        elementos.add(destruivel3);
        elementos.add(destruivel4);
        elementos.add(destruivel5);
        elementos.add(red_bumper);
        elementos.add(blue_bumper);
        elementos.add(green_bumper);
        elementos.add(shooter_lane);
        elementos.add(R_U_M_Triangle);
        elementos.add(L_U_M_Triangle);
        elementos.add(whiteline);
        elementos.add(stopL);
        elementos.add(stopR);

        elementos.add(right_flipper);
        elementos.add(left_flipper);
        elementos.add(left_up_flipper);
        elementos.add(right_up_flipper);
    }

    @Override
    public void descarregar() {

    }

    @Override
    public void atualizar() {
        if (input != null) {
            bola.atualiza();
            right_flipper.atualiza();
            right_up_flipper.atualiza();
            left_flipper.atualiza();
            left_up_flipper.atualiza();
            shooter_lane.atualiza();
        }

        float quicacidade = 0.8f;
        float quicacidadeFlipper = 3.0f;

        for(Elemento e : elementos){
            if(e instanceof PinballPolygon) {
                PinballPolygon p = (PinballPolygon) e;

                //colisao com os poligonos
                if (p.colide(bola)) {
                    p.setBorderColor(Color.WHITE);
                    if(p instanceof BreakablePolygon){
                        Jogo.setPontos(Jogo.getPontos() + 50);
                        p.setAtivo(false);
                        elementos.remove(p);
                        new AudioManager(".\\src\\file\\management\\audio\\audio_destruivel.wav").play();
                        break;
                    }
                    if (p instanceof WhiteLine) {
                        Jogo.setPontos(Jogo.getPontos() + 200);
                        continue;
                    }
                    if (p instanceof  StopPolygon){
                        bola.setPx(bola.getMovPx() - bola.getVelX());
                        bola.setPy(bola.getMovPy() - bola.getVelY());

                        Vector2 normal = p.getNormal(bola);
                        new AudioManager(".\\src\\file\\management\\audio\\audio_slow.wav").play();

                        bola.setPx(bola.getMovPx() + normal.getX() * 4.0f);
                        bola.setPy(bola.getMovPy() + normal.getY() * 4.0f);

                        bola.quicar(normal, 1);
                        continue;
                    } else{
                        new AudioManager(".\\src\\file\\management\\audio\\audio_hit.wav").play();
                    }
                    Jogo.setPontos(Jogo.getPontos() + 15);
                    bola.setPx(bola.getMovPx() - bola.getVelX());
                    bola.setPy(bola.getMovPy() - bola.getVelY());

                    Vector2 normal = p.getNormal(bola);

                    bola.quicar(normal, quicacidade);
                    break;
                } else{
                    if(! (p instanceof BreakablePolygon))
                        p.setBorderColor(new Color(120, 0, 92));
                }
            }else if(e instanceof Flipper){
                Flipper f = (Flipper) e;

                if (f.colide(bola)) {
                    Jogo.setPontos(Jogo.getPontos() + 10);
                    bola.setPx(bola.getMovPx() - bola.getVelX());
                    bola.setPy(bola.getMovPy() - bola.getVelY());

                    bola.quicar(f.getNormal(bola), quicacidadeFlipper);
                    new AudioManager(".\\src\\file\\management\\audio\\audio_hit.wav").play();
                    break;
                }
            }else if(e instanceof Border){
                Border b = (Border) e;

                int margem = 25;

                //colisao na borda da esquerda
                if(bola.getPx() < b.getPx() + margem){
                    bola.setPx(b.getMovPx() + margem);
                    bola.setVelX(bola.getVelX() * -quicacidade);
                }

                //colisao na borda da direita
                if(bola.getPx() + bola.getLargura() > b.getPx() + e.getLargura() - margem){
                    bola.setPx(b.getMovPx() + b.getLargura() - margem - bola.getLargura());
                    bola.setVelX(bola.getVelX() * -quicacidade);
                }

                //colisao no teto
                if(bola.getPy() < b.getPy() + margem){
                    bola.setPy(e.getMovPy() + margem);
                    bola.setVelY(bola.getVelY() * -quicacidade);
                }

                if(bola.getPy() > b.getAltura() + b.getPy()){
                    //bola MORREU
                    bola.setPx(745);
                    bola.setPy(750);
                    bola.setVelX(0);
                    bola.setVelY(0);
                    this.shooter_lane.setAtivo(true);
                    new AudioManager(".\\src\\file\\management\\audio\\audio_derrota.wav").play();

                    Jogo.setVidas(Jogo.getVidas() - 1);

                    if(Jogo.getVidas() < 0){
                        String nomeJogador = JOptionPane.showInputDialog("Digite seu nome");
                        if(nomeJogador != null && !nomeJogador.isEmpty() && !nomeJogador.contains(";")){
                            ranking.addPlayer(new Player(nomeJogador, Jogo.getPontos()));
                        }
                        ranking.renderRanking();
                        Jogo.finalizarJogo();
                    }
                }
            } else if(e instanceof  Bumper){
                Bumper b = (Bumper) e;

                if (b.colide(bola)) {
                    new AudioManager(".\\src\\file\\management\\audio\\audio_hit.wav").play();
                    bola.setPy(bola.getMovPy() - bola.getVelY());
                    bola.setPx(bola.getMovPx() - bola.getVelX());

                    Vector2 normal = b.getNormal(bola);

                    bola.setPx(bola.getMovPx() + normal.getX() * 3.0f);
                    bola.setPy(bola.getMovPy() + normal.getY() * 3.0f);

                    bola.quicar(normal, b.getBump_force());
                    break;
                }
            } else if(e instanceof ShooterLane){
                ShooterLane l = (ShooterLane) e;
                if (l.colide(bola)) {
                    if (this.input.isShooterReleased()) {
                        int forcaMax = 100;
                        bola.setVelY(-forcaMax);
                        bola.setPy(bola.getPy() - 50);
                        l.setAtivo(false);
                    }if ((this.input.isShooterCharging()) || (l.getPy() <= l.getMin_charge())) {
                        bola.setPy(l.getPy() - bola.getAltura());
                        bola.setVelY(0);
                        bola.setVelX(0);
                    }
                }
            }
        }
    }

    @Override
    public void desenhar(Graphics2D g) {
        R_D_Triangle.desenha(g);
        L_D_Triangle.desenha(g);
        L_U_Triangle.desenha(g);
        R_U_Triangle.desenha(g);
        R_R_Line.desenha(g);
        L_L_Line.desenha(g);
        L_M_Line.desenha(g);
        R_M_Line.desenha(g);
        R_D_D_Triangle.desenha(g);
        L_D_D_Triangle.desenha(g);
        L_M_Triangle.desenha(g);
        R_M_Triangle.desenha(g);
        border.desenha(g);
        right_flipper.desenha(g);
        left_flipper.desenha(g);
        right_up_flipper.desenha(g);
        left_up_flipper.desenha(g);
        red_bumper.desenha(g);
        blue_bumper.desenha(g);
        green_bumper.desenha(g);
        R_U_M_Triangle.desenha(g);
        L_U_M_Triangle.desenha(g);
        whiteline.desenha(g);
        stopR.desenha(g);
        stopL.desenha(g);
        if(shooter_lane.isAtivo()){
            shooter_lane.desenha(g);
        }


        if(destruivel1.isAtivo()){
            destruivel1.desenha(g);
        }
        if(destruivel2.isAtivo()){
            destruivel2.desenha(g);
        }
        if(destruivel3.isAtivo()){
            destruivel3.desenha(g);
        }
        if(destruivel4.isAtivo()){
            destruivel4.desenha(g);
        }
        if(destruivel5.isAtivo()){
            destruivel5.desenha(g);
        }

        if (bola != null) {
            bola.desenha(g);
        }

        textoPontos.desenha(g, String.format("Pontos: %d", Jogo.getPontos()), 35, 45);
        textoVidas.desenha(g, String.format("Vidas: %d", Jogo.getVidas()), 35, 70);
    }

    public Input getInput() {
        return input;
    }

    public void setInput(Input input) {
        this.input = input;
    }
}
