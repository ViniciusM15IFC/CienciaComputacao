package Javamon;

public class Batalha {
    private Treinador treinador1;
    private Treinador treinador2;

    public Batalha(Treinador treinador1, Treinador treinador2) {
        this.treinador1 = treinador1;
        this.treinador2 = treinador2;
    }

    public boolean podeAgir(Pokemon p) {
        Estado e = p.getEstado();

        if (e == Estado.CONGELADO) {
            if (Math.random() < 0.20) { // 20% de chance de descongelar
                p.setEstado(Estado.NORMAL);
                System.out.println(p.getNome() + " descongelou!");
                return true;
            }
            System.out.println(p.getNome() + " está congelado e não pode agir!");
            return false;
        } 
        else if (e == Estado.DORMINDO) {
            if (Math.random() < 0.33) { // 33% de chance de acordar
                p.setEstado(Estado.NORMAL);
                System.out.println(p.getNome() + " acordou!");
                return true;
            }
            System.out.println(p.getNome() + " está dormindo!");
            return false;
        } 
        else if (e == Estado.PARALISADO) {
            if (Math.random() < 0.25) {
                System.out.println(p.getNome() + " está paralisado e não pode agir!");
                return false;
            }
            System.out.println(p.getNome() + " está paralisado, mas conseguiu agir!");
        } 
        else if (e == Estado.CONFUSO) {
            System.out.println(p.getNome() + " está confuso!");
            if (Math.random() < 0.50) {
                System.out.println(p.getNome() + " atacou a si mesmo devido à confusão!");
                int danoConfusao = Math.max(1, (int) ((double) p.getAtaque() / p.getDefesa() * 40));
                p.setHp(p.getHp() - danoConfusao);
                return false; // Perde o ataque pois se bateu
            }
        }
        return true;
    }

    // 2. Aplica danos contínuos no FINAL do turno (Queimado / Envenenado)
    public void aplicarDanoDeEstado(Treinador treinador) {
        Pokemon p = treinador.getEmBatalha();
        if (p.getHp() <= 0) return;

        Estado e = p.getEstado();
        if (e == Estado.QUEIMADO || e == Estado.ENVENENADO) {
            String msg = (e == Estado.QUEIMADO) ? " está sofrendo com a queimadura!" : " está sofrendo com o veneno!";
            System.out.println(p.getNome() + msg);
            int dano = Math.max(1, p.getHpMax() / 8);
            p.setHp(p.getHp() - dano);
            
            verificarDesmaio(treinador);
        }
    }

    // Método auxiliar para checar desmaio e forçar troca
    private boolean verificarDesmaio(Treinador treinador) {
        if (treinador.getEmBatalha().getHp() <= 0) {
            System.out.println(treinador.getEmBatalha().getNome() + " desmaiou!");
            if (treinador.getJavamonsAtivos() > 0) {
                while (!treinador.trocarJavamon()) {
                    System.out.println("Escolha um Javamon vivo!");
                }
            }
            return true;
        }
        return false;
    }

    // Executa o turno de um treinador (retorna true se o oponente desmaiou)
    private boolean executarTurnoTreinador(Treinador atacante, Treinador defensor) {
        System.out.println("\nVez de " + atacante.getNome() + "!");
        
        // Verifica se o estado impede o Pokémon de agir
        if (podeAgir(atacante.getEmBatalha())) {
            while (!atacante.turno(defensor)) {
                System.out.println("Opção inválida! Tente novamente.");
            }
        } else {
            // Caso tenha se machucado na confusão e desmaiado
            verificarDesmaio(atacante);
        }

        // Verifica se o defensor desmaiou com o ataque
        return verificarDesmaio(defensor);
    }

    public void passarTurno(Pokemon javamon1, Pokemon javamon2) {
        Treinador primeiro = (javamon1.getVelocidade() >= javamon2.getVelocidade()) ? treinador1 : treinador2;
        Treinador segundo  = (primeiro == treinador1) ? treinador2 : treinador1;

        System.out.println(primeiro.getNome() + " agirá primeiro!");

        // Primeiro age; se o segundo desmaiar, encerra a rodada aqui
        if (executarTurnoTreinador(primeiro, segundo)) {
            return;
        }

        // Segundo age
        executarTurnoTreinador(segundo, primeiro);

        // No final da rodada, aplica dano de queimadura/veneno nos dois em campo
        aplicarDanoDeEstado(treinador1);
        aplicarDanoDeEstado(treinador2);
    }

    public void iniciarBatalha() {
        while (treinador1.getJavamonsAtivos() > 0 && treinador2.getJavamonsAtivos() > 0) {
            Pokemon javamon1 = treinador1.getEmBatalha();
            Pokemon javamon2 = treinador2.getEmBatalha();

            System.out.println("\n-----------------------------------------");
            System.out.println(treinador1.getNome() + " está com " + javamon1.getNome() + " (HP: " + javamon1.getHp() + "/" + javamon1.getHpMax() + ")");
            System.out.println(treinador2.getNome() + " está com " + javamon2.getNome() + " (HP: " + javamon2.getHp() + "/" + javamon2.getHpMax() + ")");

            passarTurno(javamon1, javamon2); // Chamada que faltava!
        }

        if (treinador1.getJavamonsAtivos() <= 0) {
            System.out.println("\n" + treinador2.getNome() + " venceu a batalha!");
        } else {
            System.out.println("\n" + treinador1.getNome() + " venceu a batalha!");
        }
    }
}
