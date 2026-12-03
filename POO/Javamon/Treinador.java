package Javamon;

import java.util.Scanner;

public class Treinador {
    private String nome;
    private Pokemon[] javamons;
    private Pokemon emBatalha;

    Scanner scanner = new Scanner(System.in);

    public Treinador(String nome) {
        this.nome = nome;
        this.javamons = new Pokemon[6];
        this.emBatalha = javamons[0];
    }

    public int menu(int menu) {
        if (menu == 1) {
            System.out.println("Escolha uma ação:");
            System.out.println("1. Atacar");
            System.out.println("2. Trocar Javamon");
        } else if (menu == 2) {
            System.out.println("Escolha um Javamon para trocar:");
            for (int i = 0; i < javamons.length; i++) {
                if (javamons[i] != null && javamons[i].getHp() > 0 && javamons[i] != emBatalha) {
                    System.out.println((i + 1) + ". " + javamons[i].getNome());
                }
            }
        } else if (menu == 3) {
            System.out.println("Escolha um movimento:");
            for (int i = 0; i < emBatalha.getMovimentos().length; i++) {
                if (emBatalha.getMovimentos()[i] != null) {
                    System.out.println((i + 1) + ". " + emBatalha.getMovimentos()[i].getNome());
                }
            }
        }

        return scanner.nextInt();
    }

    public boolean escolherMovimento(Movimento movimento, Treinador oponente) {
        return movimento.usarMovimento(emBatalha, oponente.getEmBatalha());
    }

    public boolean turno(Treinador oponente) {
        int acao = menu(1);
        if (acao == 1) {
            int movimentoIndex = menu(3) - 1;
            if (movimentoIndex >= 0 && movimentoIndex < emBatalha.getMovimentos().length) {
                Movimento movimento = emBatalha.getMovimentos()[movimentoIndex];
                if (movimento != null) {
                    return escolherMovimento(movimento, oponente);
                }
            }
        } else if (acao == 2) {
            return trocarJavamon();
        }
        return false;
    }

    public boolean trocarJavamon() {
        int indice = menu(2) - 1;
        if (indice >= 0 && indice < javamons.length && javamons[indice] != null && javamons[indice].getHp() > 0 && javamons[indice] != emBatalha) {
            emBatalha = javamons[indice];
            return true;
        }
        return false;
    }

    public boolean adicionarJavamon(Pokemon javamon) {
        for (int i = 0; i < javamons.length; i++) {
            if (javamons[i] == null) {
                javamons[i] = javamon;
                if (i == 0) {
                    this.emBatalha = javamon;
                }
                return true;
            }
        }
        return false;
    }

    public Pokemon getEmBatalha() {
        return emBatalha;
    }

    public String getNome() {
        return nome;
    }

    public int getJavamonsAtivos() {
        int count = 0;
        for (Pokemon javamon : javamons) {
            if (javamon != null && javamon.getHp() > 0) {
                count++;
            }
        }
        return count;
    }
}
