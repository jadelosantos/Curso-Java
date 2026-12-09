package s052_Singleton;

public class MainGestorPartidas {
    static void main() {
        GestorPartidas g1 = GestorPartidas.getInstancia();
        GestorPartidas g2 = GestorPartidas.getInstancia();
        g1.iniciarPartida("Pepito");
        g1.setNombreJugador("Juan");
        g2.setNombreJugador("Pedro");
        g1.setNivelJugador(10);
        System.out.println(g1);
        g2.setNivelJugador(20);
        System.out.println(g1);
        g1.subirNivel();
        System.out.println(g1);
    }
}
