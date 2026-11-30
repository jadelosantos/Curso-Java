public class Jugador {
    private int idJugador;
    private String nombre;
    private String email;
    private int nivel;
    private int puntos;

    public Jugador(int idJugador, String nombre, String email, int nivel, int puntos) {
        this.idJugador = idJugador;
        this.nombre = nombre;
        this.email = email;
        this.nivel = nivel;
        this.puntos = puntos;
    }

    public void jugarPartida(){
        System.out.println("Iniciando partida");
    }

    public void sumarPuntos(int puntos){
        System.out.println(this.puntos += puntos);
    }

    public void subirNivel(){
        System.out.println(++this.nivel);
    }


    public String verPerfil() {
        final StringBuilder sb = new StringBuilder();
        sb.append("idJugador:").append(idJugador).append('\n');
        sb.append("nombre:").append(nombre).append('\n');
        sb.append("email:'").append(email).append('\n');
        sb.append("nivel:").append(nivel).append('\n');
        sb.append("puntos:").append(puntos).append('\n');
        return sb.toString();
    }



    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
