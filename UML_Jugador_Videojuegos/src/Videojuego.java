public class Videojuego {
    private long idJuego;
    private String titulo;
    private String genero;
    private String plataforma;
    private double precio;


    public Videojuego(long idJuego, String titulo, String genero, String plataforma, double precio) {
        this.idJuego = idJuego;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.precio = precio;
    }

    public void iniciarJuego(){
        System.out.println("Iniciando juego...");
    }

    public double actualizarPrecio(double precio){
        System.out.println(this.precio += precio);
        return this.precio;
    }

    public String obtenerInfo(){
        return mostrarDetalles();
    }

    public String mostrarDetalles() {
        final StringBuilder sb = new StringBuilder();
        sb.append("idJuego:").append(idJuego).append('\n');
        sb.append("titulo:").append(titulo).append('\n');
        sb.append("genero:").append(genero).append('\n');
        sb.append("plataforma:").append(plataforma).append('\n');
        sb.append("precio:").append(precio).append('€');
        return sb.toString();
    }

    public long getIdJuego() {
        return idJuego;
    }

    public void setIdJuego(long idJuego) {
        this.idJuego = idJuego;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
