package system;
import java.awt.event.*;


public class Input extends KeyAdapter {
    private boolean was_charging = false;

    public boolean isLeftFlipperActive() {
        return Jogo.controleTecla[Jogo.Tecla.ESQUERDA.ordinal()];
    }

    public boolean isRightFlipperActive() {
        return Jogo.controleTecla[Jogo.Tecla.DIREITA.ordinal()];
    }

    public boolean isShooterCharging() {
        return Jogo.controleTecla[Jogo.Tecla.BAIXO.ordinal()] ||
                Jogo.controleTecla[Jogo.Tecla.BA.ordinal()];
    }

    public boolean isShooterReleased() {
        boolean is_charging = isShooterCharging();
        boolean released = (was_charging) && (!is_charging);
        was_charging = is_charging;

        return released;
    }
}