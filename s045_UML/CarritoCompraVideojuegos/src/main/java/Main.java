public class Main {
    public static void main(String[] args) {
        Videojuego juego1 = new Videojuego();
        juego1.setTitulo("Minecraft");
        juego1.setPrecio(29.99);

        Videojuego juego2 = new Videojuego();
        juego2.setTitulo("Stardew Valley");
        juego2.setPrecio(13.99);

        CarritoCompra carrito = new CarritoCompra(new java.util.ArrayList<>(), 0);
        carrito.anadirJuego(juego1);
        carrito.anadirJuego(juego2);

        System.out.println("Juegos en el carrito:");
        for (Videojuego juego : carrito.getArticulos()) {
            System.out.println(juego);
            System.out.println();
        }

        System.out.printf("Total de la compra: %.2f €%n", carrito.calcularTotal());
    }
}
