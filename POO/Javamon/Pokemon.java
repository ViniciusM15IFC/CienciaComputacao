package Javamon;

import java.util.Arrays;

public class Pokemon {
    private String nome;
    private int hp;
    private int hpMax;
    private int ataque;
    private int defesa;
    private int ataqueEspecial;
    private int defesaEspecial;
    private int velocidade;
    private Tipo[] tipos;
    private Movimento[] movimentos;
    private Estado estado;
    private float statusMultiplicador[];

    public Pokemon(String nome, int hp, int ataque, int defesa, int ataqueEspecial, int defesaEspecial, int velocidade, Tipo... tipos) {
        this.nome = nome;
        this.hp = hp;
        this.hpMax = hp;
        this.ataque = ataque;
        this.defesa = defesa;
        this.ataqueEspecial = ataqueEspecial;
        this.defesaEspecial = defesaEspecial;
        this.velocidade = velocidade;
        this.tipos = tipos;
        this.movimentos = new Movimento[4];
        this.statusMultiplicador = new float[5];
        Arrays.fill(this.statusMultiplicador, 1.0f);
        this.estado = Estado.NORMAL;
    }

    public boolean aprenderGolpe(Movimento movimento) {
        if (movimento == null) {
            return false;
        }

        if(movimento.getTipo() == null) {
            return false;
        }

        for (int i = 0; i < movimentos.length; i++) {
            if (movimentos[i] == null) {
                movimentos[i] = movimento;
                return true;
            }
        }
        return false;
    }

    public boolean removerGolpe(int pos) {
        int index = pos - 1;
        if (index < 0 || index >= movimentos.length) {
            return false;
        }
        movimentos[index] = null;
        return true;
    }

    public String getNome() {
        return nome;
    }

    public int getHpMax() {
        return hpMax;
    }

    public int getHp() {
        if(hp < 0) {
            return 0;
        }
        return hp;
    }
    public void setHp(int hp) {
        this.hp = hp;
        System.out.println("O HP de " + nome + " agora é: " + this.getHp() + "/" + this.getHpMax());
    }
    public int getAtaque() {
        return (int)(ataque * statusMultiplicador[0]);
    }

    public int getDefesa() {
        return (int)(defesa * statusMultiplicador[1]);
    }
    public int getAtaqueEspecial() {
        return (int)(ataqueEspecial * statusMultiplicador[2]);
    }

    public int getDefesaEspecial() {
        return (int)(defesaEspecial * statusMultiplicador[3]);
    }
    
    public int getVelocidade() {
        return (int)(velocidade * statusMultiplicador[4]);
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
        System.out.println( nome + " Está " + this.estado);
    }

    public Estado getEstado() {
        return estado;
    }

    public Tipo[] getTipos() {
        return tipos;
    }

    public Movimento[] getMovimentos() {
        return movimentos;
    }
}


