public class Main {
    public static void main(String[] args) {

        ControlPokemon control = new ControlPokemon();

        // Pokémon del entrenador 1
        Pokemon poke1 = new Pokemon("Pikachu", "eléctrico", 55, 40, "Impacto Relámpago", "ataque", -10, 30);
        Pokemon poke2 = new Pokemon("Charizard", "fuego", 84, 78, "Llama Final", "ataque", 15, 30);
        Pokemon poke3 = new Pokemon("Bulbasaur", "planta", 49, 49, "Escudo Natural", "defensa", 20, 30);
        Pokemon poke4 = new Pokemon("Squirtle", "agua", 48, 65, "Burbuja", "ataque", 10, 30);

        if (!control.agregarPokemon(poke1) || !control.agregarPokemon(poke2) ||
            !control.agregarPokemon(poke3) || !control.agregarPokemon(poke4)) {
            System.out.println("Error: Pokémon repetido en entrenador 1");
            return;
        }

        Entrenador entrenador1 = new Entrenador("Dany", poke1, poke2, poke3, poke4);

        System.out.println("Entrenador: " + entrenador1.getNombre());
        System.out.println("Pokémon, tipo y habilidades especiales:");
        System.out.println("- " + poke1.getNombre() + " | Tipo: " + poke1.getTipo() +"| Habilidad: " + poke1.getNombreHabilidad());
        System.out.println("- " + poke2.getNombre() + " | Tipo: " + poke2.getTipo() +"| Habilidad: " + poke2.getNombreHabilidad());
        System.out.println("- " + poke3.getNombre() + " | Tipo: " + poke3.getTipo() +"| Habilidad: " + poke3.getNombreHabilidad());
        System.out.println("- " + poke4.getNombre() + " | Tipo: " + poke4.getTipo() +"| Habilidad: " + poke4.getNombreHabilidad());

        System.out.println("-----------------");

        // Pokémon del entrenador 2
        Pokemon poke5 = new Pokemon("Magnemite", "eléctrico", 35, 70, "Imán", "ataque", 10, 30);
        Pokemon poke6 = new Pokemon("Oddish", "planta", 50, 55, "Polvo Veneno", "defensa", 20, 30);
        Pokemon poke7 = new Pokemon("Vulpix", "fuego", 41, 40, "Llama Ilusoria", "ataque", 10, 30);
        Pokemon poke8 = new Pokemon("Poliwag", "agua", 50, 40, "Burbuja Veloz", "ataque", 15, 30);

        if (!control.agregarPokemon(poke5) || !control.agregarPokemon(poke6) ||
            !control.agregarPokemon(poke7) || !control.agregarPokemon(poke8)) {
            System.out.println("Error: Pokémon repetido en entrenador 2");
            return;
        }

        Entrenador entrenador2 = new Entrenador("María", poke5, poke6, poke7, poke8);

        System.out.println("Entrenadora: " + entrenador2.getNombre());
        System.out.println("Pokémon, tipo y habilidades especiales:");
        System.out.println("- " + poke5.getNombre() + " | Tipo: " + poke5.getTipo() +"| Habilidad: " + poke5.getNombreHabilidad());
        System.out.println("- " + poke6.getNombre() + " | Tipo: " + poke6.getTipo() +"| Habilidad: " + poke6.getNombreHabilidad());
        System.out.println("- " + poke7.getNombre() + " | Tipo: " + poke7.getTipo() +"| Habilidad: " + poke7.getNombreHabilidad());
        System.out.println("- " + poke8.getNombre() + " | Tipo: " + poke8.getTipo() +"| Habilidad: " + poke8.getNombreHabilidad());

        // Combate
        Pelea pelea = new Pelea(entrenador1, entrenador2);
        Pelea.ResultadoPelea resultado = pelea.iniciarPelea();

        System.out.println("\n--- RESULTADO DEL COMBATE ---");
        for (int i = 0; i < 4; i++) {
            System.out.print("Ronda " + (i + 1) + ": ");
            if (resultado.ganadorRonda[i] == 1) {
                System.out.println(entrenador1.getNombre() + " gana la ronda");
            } else if (resultado.ganadorRonda[i] == 2) {
                System.out.println(entrenador2.getNombre() + " gana la ronda");
            } else {
                System.out.println("Empate");
            }
        }

        System.out.println("\nRondas ganadas por " + entrenador1.getNombre() + ": " + resultado.rondasGanadas1);
        System.out.println("Rondas ganadas por " + entrenador2.getNombre() + ": " + resultado.rondasGanadas2);
        if (resultado.ganadorFinal == 1) {
            System.out.println("\n¡Gana el combate: " + entrenador1.getNombre() + "!");
        } else if (resultado.ganadorFinal == 2) {
            System.out.println("\n¡Gana el combate: " + entrenador2.getNombre() + "!");
        } else {
            System.out.println("\n¡El combate termina en empate!");
        }
    }
}
