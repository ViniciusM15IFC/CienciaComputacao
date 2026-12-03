package Javamon;

public abstract class Movimento {
    protected String nome;
    protected int precisao;
    protected Tipo tipo;

    public Movimento(String nome, int precisao, Tipo tipo) {
        this.nome = nome;
        this.precisao = precisao;
        this.tipo = tipo;
    }

    public abstract boolean usarMovimento(Pokemon atacante, Pokemon defensor);

    public Tipo getTipo() {
        return this.tipo;
    }

    public boolean acertou(int a) {
        int chance = (int) (Math.random() * 100);
        return chance < a;
    }

    public String getNome() {
        return this.nome;
    }

    public String toString() {
        return nome;
    }

    public float efetividade(Tipo tipoDefensor) {
        if (tipo.getSuperEfetivos() != null && tipo.getSuperEfetivos().contains(tipoDefensor)) {
            return 2.0f; // Super efetivo
        } else if (tipo.getNaoEfetivos() != null && tipo.getNaoEfetivos().contains(tipoDefensor)) {
            return 0.5f; // Não efetivo
        } else if (tipo.getImunes() != null && tipo.getImunes().contains(tipoDefensor)) {
            return 0.0f; // Imune
        } else {
            return 1.0f; // Normal
        }
    }
}
