package Javamon;

public class Main {
    public static void main(String[] args) {
        // 1. Criando os Tipos
        Tipo fogo = new Tipo("Fogo");
        Tipo agua = new Tipo("Água");
        Tipo planta = new Tipo("Planta");
        Tipo eletrico = new Tipo("Elétrico");
        Tipo normal = new Tipo("Normal");

        // Configurando vantagens e desvantagens
        fogo.addSuperEfetivos(planta);
        fogo.addNaoEfetivos(agua, fogo);

        agua.addSuperEfetivos(fogo);
        agua.addNaoEfetivos(planta, agua);

        planta.addSuperEfetivos(agua);
        planta.addNaoEfetivos(fogo, planta);

        eletrico.addSuperEfetivos(agua);
        eletrico.addNaoEfetivos(planta, eletrico);

        // 2. Criando os Movimentos (Somente AtaqueEspecial)
        Movimento estrelaCadente = new AtaqueEspecial("Estrela Cadente", 100, normal, 60);
        Movimento lancaChamas = new AtaqueEspecial("Lança-Chamas", 100, fogo, 90, Estado.QUEIMADO, 10);
        Movimento brasas = new AtaqueEspecial("Brasas", 100, fogo, 40, Estado.QUEIMADO, 10);
        Movimento jatoDeAgua = new AtaqueEspecial("Jato de Água", 100, agua, 40);
        Movimento pulsoDeAgua = new AtaqueEspecial("Pulso de Água", 100, agua, 60, Estado.CONFUSO, 20);
        Movimento folhaMagica = new AtaqueEspecial("Folha Mágica", 100, planta, 60);
        Movimento bombaDeLodo = new AtaqueEspecial("Bomba de Lodo", 100, planta, 90, Estado.ENVENENADO, 30);
        Movimento choqueDoTrovao = new AtaqueEspecial("Choque do Trovão", 100, eletrico, 40, Estado.PARALISADO, 10);
        Movimento raio = new AtaqueEspecial("Raio", 100, eletrico, 90, Estado.PARALISADO, 10);

        // 3. Criando os Javamons e ensinando os golpes
        Pokemon pikachu = new Pokemon("Pikachu", 100, 55, 40, 50, 50, 90, eletrico);
        pikachu.aprenderGolpe(choqueDoTrovao);
        pikachu.aprenderGolpe(raio);
        pikachu.aprenderGolpe(estrelaCadente);

        Pokemon charizard = new Pokemon("Charizard", 150, 84, 78, 109, 85, 100, fogo);
        charizard.aprenderGolpe(lancaChamas);
        charizard.aprenderGolpe(brasas);
        charizard.aprenderGolpe(estrelaCadente);

        Pokemon blastoise = new Pokemon("Blastoise", 160, 83, 100, 85, 105, 78, agua);
        blastoise.aprenderGolpe(jatoDeAgua);
        blastoise.aprenderGolpe(pulsoDeAgua);

        Pokemon venusaur = new Pokemon("Venusaur", 160, 82, 83, 100, 100, 80, planta);
        venusaur.aprenderGolpe(folhaMagica);
        venusaur.aprenderGolpe(bombaDeLodo);

        // 4. Criando os Treinadores e montando os times
        Treinador ash = new Treinador("Ash");
        ash.adicionarJavamon(pikachu);
        ash.adicionarJavamon(charizard);

        Treinador gary = new Treinador("Gary");
        gary.adicionarJavamon(blastoise);
        gary.adicionarJavamon(venusaur);

        // 5. Iniciando a Batalha!
        Batalha batalha = new Batalha(ash, gary);
        batalha.iniciarBatalha();
    }
}
