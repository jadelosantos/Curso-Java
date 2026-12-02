public class Videojuego {
    private String titulo;
    private double precio;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Titulo: ").append(titulo).append('\n');
        sb.append("Precio: ").append(precio);
        return sb.toString();
    }
}
