package Javamon;

public class MovimentoStatus extends Movimento implements Efeito {
    private Estado status;
    private boolean autoAplicado;

    public MovimentoStatus(String nome, int precisao, Tipo tipo, Estado status, boolean autoAplicado) {
        super(nome, precisao, tipo);
        this.status = status;
        this.autoAplicado = autoAplicado;
    }

    public boolean aplicarEfeito(Pokemon atacante, Pokemon defensor) {
        if(autoAplicado) {
            atacante.setEstado(status);
        } else {
            defensor.setEstado(status);
        }
        return true;
    }

    public Estado getStatus() {
        return status;
    }

    public boolean usarMovimento(Pokemon atacante, Pokemon defensor) {
        return aplicarEfeito(atacante, defensor);
    }
    
}
