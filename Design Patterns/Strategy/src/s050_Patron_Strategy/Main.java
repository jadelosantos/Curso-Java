package s050_Patron_Strategy;

public class Main {
    public static void main(String[] args) {
        Personaje personaje = new Personaje("Alex");

        System.out.println("Movimiento al caminar:");
        personaje.realizarMovimiento(1);

        System.out.println("Movimiento al correr:");
        personaje.realizarMovimiento(2);

        System.out.println("Movimiento al volar:");
        personaje.realizarMovimiento(3);
    }
}
