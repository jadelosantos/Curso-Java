import java.util.ArrayList;

public class CarritoCompra {
    private ArrayList<Videojuego> articulos = new ArrayList<>();
    private double total;

    public CarritoCompra(ArrayList<Videojuego> articulos, double total) {
        this.articulos = articulos;
        this.total = total;
    }

    public void anadirJuego(Videojuego juego){
        articulos.add(juego);
    }

    public double calcularTotal(){
        total = 0;
        for (Videojuego juego : articulos) {
            total += juego.getPrecio();
        }
        return total;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Articulos: ").append(articulos);
        sb.append("Total: ").append(total);
        return sb.toString();
    }

    public ArrayList<Videojuego> getArticulos() {
        return articulos;
    }

    public void setArticulos(ArrayList<Videojuego> articulos) {
        this.articulos = articulos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
