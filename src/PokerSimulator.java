public class PokerSimulator {
    public static void main(String[] args) {
        // 1. Crear el Deck (inicializa y almacena las 52 cartas)
        System.out.println("--- 1. Creando e Inicializando el Deck ---");
        Deck myDeck = new Deck();

        System.out.println("Deck inicializado con 52 cartas. Listo para jugar.");

        System.out.println("\n--- 2. Llamada al método shuffle() ---");
        myDeck.shuffle(); // Imprime: "Se mezcló el Deck." [cite: 22, 23]

        System.out.println("\n--- 3. Llamada al método head() ---");
        // Muestra y remueve la primera carta. Imprime el formato: "{Palo},{Color},{Valor}Quedan X cartas en deck" [cite: 24, 25, 26]
        myDeck.head();

        System.out.println("\n--- 4. Llamada al método pick() ---");
        // Selecciona, muestra y remueve una carta al azar. Imprime el formato requerido. [cite: 27, 28, 29]
        myDeck.pick();

        // --- 5. Simular Repartir una Mano de 5 Cartas (Hand) ---
        System.out.println("\n--- 5. Llamada al método hand() ---");
        // Devuelve un arreglo de 5 cartas y las remueve. Imprime el formato requerido. [cite: 30, 31, 32]
        Card[] playerHand = myDeck.hand();

        // Opcional: Mostrar que las cartas repartidas están en el arreglo devuelto
        if (playerHand.length > 0) {
            System.out.println(" ");
            System.out.println("Cartas entregadas al jugador:");
            for (Card card : playerHand) {
                System.out.println("- " + card.toString());
            }
        }

        // --- 6. Demostrar el estado final del Deck ---
        System.out.println("\n--- 6. Estado final del Deck ---");
        myDeck.head();
    }
}