package s052_Singleton;

public class GestorPartidas {
    private static final GestorPartidas INSTANCIA = new GestorPartidas();
    private String nombreJugador;
    private int nivelJugador;

    public static GestorPartidas getInstancia(){
        return INSTANCIA;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }

    public int getNivelJugador() {
        return nivelJugador;
    }

    public void setNivelJugador(int nivelJugador) {
        this.nivelJugador = nivelJugador;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(nombreJugador).append('\n');
        sb.append("Nivel de jugador: ").append(nivelJugador);
        return sb.toString();
    }
}
