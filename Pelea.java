public class Pelea {
    private Entrenador entrenador1;
    private Entrenador entrenador2;

    public Pelea(Entrenador entrenador1, Entrenador entrenador2) {
        this.entrenador1 = entrenador1;
        this.entrenador2 = entrenador2;
    }

    public ResultadoPelea iniciarPelea() {
        int rondasGanadas1 = 0;
        int rondasGanadas2 = 0;
        int[] ganadorRonda = new int[4]; // 1: gana entrenador1, 2: gana entrenador2, 0: empate

        for (int ronda = 1; ronda <= 4; ronda++) {
            Pokemon poke1 = obtenerPokemonPorRonda(entrenador1, ronda);
            Pokemon poke2 = obtenerPokemonPorRonda(entrenador2, ronda);

            boolean usarHabilidad1 = Math.random() < 0.5;
            boolean usarHabilidad2 = Math.random() < 0.5;

            int ataqueTotal1 = poke1.getAtaque();
            int ataqueTotal2 = poke2.getAtaque();

            if (usarHabilidad1 && !poke1.isYaUsado() && poke1.activarHabilidad()) {
                ataqueTotal1 += poke1.getValorEfecto();
                poke1.marcarComoUsado();
            }
            if (usarHabilidad2 && !poke2.isYaUsado() && poke2.activarHabilidad()) {
                ataqueTotal2 += poke2.getValorEfecto();
                poke2.marcarComoUsado();
            }

            ataqueTotal1 = aplicarEfectoTipo(poke1, poke2, ataqueTotal1);
            ataqueTotal2 = aplicarEfectoTipo(poke2, poke1, ataqueTotal2);

            if (ataqueTotal1 > ataqueTotal2) {
                rondasGanadas1++;
                ganadorRonda[ronda - 1] = 1;
            } else if (ataqueTotal2 > ataqueTotal1) {
                rondasGanadas2++;
                ganadorRonda[ronda - 1] = 2;
            } else {
                ganadorRonda[ronda - 1] = 0;
            }
        }

        int ganadorFinal = 0;
        if (rondasGanadas1 > rondasGanadas2) {
            ganadorFinal = 1;
        } else if (rondasGanadas2 > rondasGanadas1) {
            ganadorFinal = 2;
        }

        return new ResultadoPelea(rondasGanadas1, rondasGanadas2, ganadorRonda, ganadorFinal);
    }

    public Entrenador getEntrenador1() {
        return entrenador1;
    }

    public void setEntrenador1(Entrenador entrenador1) {
        this.entrenador1 = entrenador1;
    }

    public Entrenador getEntrenador2() {
        return entrenador2;
    }

    public void setEntrenador2(Entrenador entrenador2) {
        this.entrenador2 = entrenador2;
    }

    // Método para obtener el Pokémon correspondiente a la ronda
    private Pokemon obtenerPokemonPorRonda(Entrenador entrenador, int ronda) {
        switch (ronda) {
            case 1: return entrenador.getPokemon1();
            case 2: return entrenador.getPokemon2();
            case 3: return entrenador.getPokemon3();
            case 4: return entrenador.getPokemon4();
            default: return null;
        }
    }

    // Aplica efecto según tipo elemental
    private int aplicarEfectoTipo(Pokemon atacante, Pokemon defensor, int ataqueBase) {
        String tipoA = atacante.getTipo().toLowerCase();
        String tipoD = defensor.getTipo().toLowerCase();

        // Ventajas elementales
        if ((tipoA.equals("fuego") && tipoD.equals("planta")) ||
            (tipoA.equals("planta") && tipoD.equals("agua")) ||
            (tipoA.equals("agua") && tipoD.equals("fuego")) ||
            (tipoA.equals("eléctrico") && tipoD.equals("agua"))) {
            return ataqueBase + 20;
        }

        // Desventajas elementales
        if ((tipoA.equals("fuego") && tipoD.equals("agua")) ||
            (tipoA.equals("planta") && tipoD.equals("fuego")) ||
            (tipoA.equals("agua") && tipoD.equals("planta")) ||
            (tipoA.equals("agua") && tipoD.equals("eléctrico"))) {
            return ataqueBase - 10;
        }

        // Neutral
        return ataqueBase;
    }

    // Clase interna para encapsular el resultado
    public static class ResultadoPelea {
        public final int rondasGanadas1;
        public final int rondasGanadas2;
        public final int[] ganadorRonda;
        public final int ganadorFinal;

        public ResultadoPelea(int r1, int r2, int[] gr, int gf) {
            this.rondasGanadas1 = r1;
            this.rondasGanadas2 = r2;
            this.ganadorRonda = gr;
            this.ganadorFinal = gf;
        }
    }
}
