package Javamon;

public class AtaqueEspecial extends Movimento implements Dano, Efeito {
    private int poder;
    private Estado estado;
    private int chanceStatus;

    public AtaqueEspecial(String nome, int precisao, Tipo tipo, int poder) {
        super(nome, precisao, tipo);
        this.poder = poder;
        this.estado = null;
        this.chanceStatus = 0;
    }

    public AtaqueEspecial(String nome, int precisao, Tipo tipo, int poder, Estado estado, int chanceStatus) {
        super(nome, precisao, tipo);
        this.poder = poder;
        this.estado = estado;
        this.chanceStatus = chanceStatus;
    }

    public boolean aplicarDano(Pokemon atacante, Pokemon defensor) {
        float efetividade = efetividade(defensor.getTipos()[0])
                * (defensor.getTipos().length > 1 ? efetividade(defensor.getTipos()[1]) : 1.0f);

        // O (float) antes de atacante.getAtaqueEspecial() resolve o problema!
        int dano = (int) (((float) atacante.getAtaqueEspecial() / defensor.getDefesaEspecial()) * this.poder
                * efetividade);

        // Garante pelo menos 1 de dano (a menos que seja imune, efetividade == 0)
        if (efetividade > 0 && dano < 1) {
            dano = 1;
        }

        if (efetividade > 1.0f) {
            System.out.println("É super efetivo!");
        } else if (efetividade < 1.0f) {
            System.out.println("Não é muito efetivo...");
        }

        defensor.setHp(defensor.getHp() - dano);

        return true;
    }

    public boolean aplicarEfeito(Pokemon atacante, Pokemon defensor) {
        if (acertou(chanceStatus)) {
            defensor.setEstado(estado);
            return true;
        }
        return false;
    }

    public boolean usarMovimento(Pokemon atacante, Pokemon defensor) {
        if (acertou(super.precisao)) {
            aplicarDano(atacante, defensor);
            if (estado != null) {
                aplicarEfeito(atacante, defensor);
            }
        }
        return true;
    }
}
