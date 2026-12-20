
package irrgarten;

import java.util.ArrayList;

/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public class TestP4 {

    private static void testCombatElement() {
    
        System.out.println("\n=== COMBAT ELEMENT ===");
    
        Weapon w = new Weapon(3.0f, 2);
        Shield s = new Shield(2.0f, 2);
    
        for (int i = 0; i < 3; i++) {
            System.out.println("Ataque: " + w.attack());
            System.out.println(w);
        }
    
        for (int i = 0; i < 3; i++) {
            System.out.println("Proteccion: " + s.protect());
            System.out.println(s);
        }
    
        System.out.println("Descartar arma: " + w.discard());
        System.out.println("Descartar escudo: " + s.discard());
    }

    private static void testLabyrinthCharacter() {

        System.out.println("\n=== LABYRINTH CHARACTER ===");

        Monster m = new Monster("Goblin", 5.0f, 4.0f);
        Player p = new Player('1', 6.0f, 8.0f);

        System.out.println(m);
        System.out.println(p);

        System.out.println("Posicion inicial monstruo: "
                + m.getRow() + ", " + m.getCol());

        System.out.println("Posicion inicial jugador: "
                + p.getRow() + ", " + p.getCol());

        m.setPos(2, 3);
        p.setPos(1, 4);

        System.out.println("Nueva posicion monstruo: "
                + m.getRow() + ", " + m.getCol());

        System.out.println("Nueva posicion jugador: "
                + p.getRow() + ", " + p.getCol());

        System.out.println("Monstruo muerto: " + m.dead());
        System.out.println("Jugador muerto: " + p.dead());
    }

    private static void testCardDeck() {

        System.out.println("\n=== CARD DECK ===");

        WeaponCardDeck weapons = new WeaponCardDeck();
        ShieldCardDeck shields = new ShieldCardDeck();

        System.out.println("--- Armas ---");

        for (int i = 0; i < 11; i++) {
            System.out.println("Carta " + (i + 1)
                    + ": " + weapons.nextCard());
        }

        System.out.println("--- Escudos ---");

        for (int i = 0; i < 11; i++) {
            System.out.println("Carta " + (i + 1)
                    + ": " + shields.nextCard());
        }
    }

    private static void testFuzzyPlayer() {

        System.out.println("\n=== FUZZY PLAYER ===");

        Player p = new Player('2', 7.0f, 8.0f);

        p.setPos(2, 3);

        FuzzyPlayer f = new FuzzyPlayer(p);

        System.out.println("--- Player original ---");
        System.out.println(p);

        System.out.println("--- FuzzyPlayer copia ---");
        System.out.println(f);

        System.out.println("Mismo objeto: " + (p == f));

        System.out.println("Mismo numero: "
                + (p.getNumber() == f.getNumber()));

        System.out.println("Misma fila: "
                + (p.getRow() == f.getRow()));

        System.out.println("Misma columna: "
                + (p.getCol() == f.getCol()));

        System.out.println("--- Comparacion de ataques ---");

        for (int i = 0; i < 5; i++) {
            System.out.println("Player: " + p.attack());
            System.out.println("FuzzyPlayer: " + f.attack());
        }
    }

    private static void testPolimorfismo() {

        System.out.println("\n=== POLIMORFISMO ===");

        Player p = new Player('3', 5.0f, 8.0f);

        ArrayList<LabyrinthCharacter> characters =
                new ArrayList<>();

        characters.add(p);
        characters.add(new FuzzyPlayer(p));
        characters.add(new Monster("Goblin", 4.0f, 6.0f));

        for (LabyrinthCharacter character : characters) {

            System.out.println("Tipo dinamico: "
                    + character.getClass().getSimpleName());

            System.out.println(character.toString());

            System.out.println("Ataque: "
                    + character.attack());
        }
    }

    private static void testDice() {

        System.out.println("\n=== DICE NEXT STEP ===");

        ArrayList<Directions> validMoves = new ArrayList<>();

        validMoves.add(Directions.UP);
        validMoves.add(Directions.DOWN);
        validMoves.add(Directions.LEFT);
        validMoves.add(Directions.RIGHT);

        float[] intelligences = {0.0f, 5.0f, 10.0f};

        int repetitions = 10000;

        for (float intelligence : intelligences) {

            int correct = 0;

            for (int i = 0; i < repetitions; i++) {

                Directions result = Dice.nextStep(
                        Directions.UP,
                        validMoves,
                        intelligence
                );

                if (result == Directions.UP) {
                    correct++;
                }
            }

            System.out.println("Inteligencia: " + intelligence);

            System.out.println("Porcentaje UP: "
                    + (100.0f * correct / repetitions) + "%");
        }
    }

    private static void testReplacePlayer() {

        System.out.println("\n=== REPLACE PLAYER ===");

        Labyrinth l = new Labyrinth(5, 5, 4, 4);

        Player p = new Player('1', 5.0f, 6.0f);

        ArrayList<Player> players = new ArrayList<>();
        players.add(p);

        l.spreadPlayers(players);

        int row = p.getRow();
        int col = p.getCol();

        System.out.println("Posicion: " + row + ", " + col);

        System.out.println("Referencia original correcta: "
                + (l.getPlayerAt(row, col) == p));

        FuzzyPlayer f = new FuzzyPlayer(p);

        l.replacePlayer(f);

        System.out.println("Referencia nueva correcta: "
                + (l.getPlayerAt(row, col) == f));

        System.out.println("Referencia antigua eliminada: "
                + (l.getPlayerAt(row, col) != p));

        System.out.println("Tipo almacenado: "
                + l.getPlayerAt(row, col)
                .getClass().getSimpleName());
    }
    


    public static void main(String[] args) {

        testCombatElement();
        testLabyrinthCharacter();
        testCardDeck();
        testFuzzyPlayer();
        testPolimorfismo();
        testDice();
        testReplacePlayer();
    }
}
