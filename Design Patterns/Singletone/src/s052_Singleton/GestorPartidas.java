package s052_Singleton;

public class GestorPartidas {
    private static GestorPartidas instancia;
    private String nombreJugador;
    private int nivelJugador;

    public GestorPartidas() {
        nombreJugador = "sin jugador";
        nivelJugador = 1;
    }

    public void iniciarPartida(String nombreJugador){
        nombreJugador = nombreJugador;
        nivelJugador = 1;
    }

    public void subirNivel(){
        nivelJugador++;
    }

    public static GestorPartidas getInstancia(){
        if(instancia == null){
            instancia = new GestorPartidas();
        }
        return instancia;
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
