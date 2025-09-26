// Ejemplo de Clase Card
public class Card {
    private String palo; // Tréboles, Corazones, Picas, Diamantes
    private String color; // Rojo, Negro
    private String valor; // 2 al 10, A, J, Q, K

    public Card(String palo, String valor) {
        this.palo = palo;
        this.valor = valor;
        // Lógica para asignar el color
        if (palo.equals("Corazones") || palo.equals("Diamantes")) {
            this.color = "rojo";
        } else {
            this.color = "negro";
        }
    }

    @Override
    public String toString() {
        return palo + ", " + color + ", " + valor + " ";
    }
    // Incluir getters si son necesarios
}