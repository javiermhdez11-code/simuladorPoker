// Ejemplo de Atributo Deck
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {
    // Usaremos un ArrayList como el principal atributo de Collection Framework
    private List<Card> cards; // Las 52 cartas

    public Deck() {
        cards = new ArrayList<>();
        inicializarDeck();
    }
    // Método para inicializar el deck
    private void inicializarDeck() {
        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        for (String palo : palos) {
            for (String valor : valores) {
                cards.add(new Card(palo, valor));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("Se mezcló el Deck."); // Imprimir mensaje requerido [cite: 22, 23]
    }

    public void head() {
        if (!cards.isEmpty()) {
            Card card = cards.remove(0); // Remover la primera carta (índice 0)
            int remaining = cards.size(); // Número de cartas restantes

            // Imprimir el formato requerido [cite: 25, 26]
            System.out.println(card.toString());
            System.out.println("Quedan " + remaining + " cartas en deck");
        } else {
            System.out.println("No hay cartas en el deck.");
        }
    }

    public void pick() {
        if (!cards.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(cards.size());

            Card card = cards.remove(randomIndex); // Remover la carta seleccionada
            int remaining = cards.size();

            // Imprimir el formato requerido [cite: 28, 29]
            System.out.println(card.toString());
            System.out.println("Quedan " + remaining + " cartas en deck");
        } else {
            System.out.println("No hay cartas en el deck.");
        }
    }

    public Card[] hand() {
        if (cards.size() >= 5) {
            Card[] hand = new Card[5];
            StringBuilder handOutput = new StringBuilder();

            for (int i = 0; i < 5; i++) {
                hand[i] = cards.remove(0); // Remover la primera carta 5 veces
                handOutput.append(hand[i].toString());
            }

            int remaining = cards.size();

            // Imprimir el formato requerido, concatenando las 5 cartas [cite: 31, 32]
            System.out.println(handOutput.toString());
            System.out.println("Quedan " + remaining + " cartas en deck");

            return hand; // Regresar el arreglo de 5 cartas
        } else {
            System.out.println("No hay suficientes cartas para formar una mano de 5.");
            return new Card[0];
        }
    }
}