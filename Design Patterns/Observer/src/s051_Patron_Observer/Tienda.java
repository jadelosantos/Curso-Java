package s051_Patron_Observer;

import java.util.ArrayList;
import java.util.List;

public class Tienda {
    private final String titulo;
    private final List<Observador> clientesSuscritos = new ArrayList<>();

    public Tienda(String titulo) {
        this.titulo = titulo;
    }

    public void suscribir(Observador cliente) {
        agregarCliente(cliente);
    }

    public void desuscribir(Observador cliente) {
        eliminarCliente(cliente);
    }

    public void agregarCliente(Observador cliente) {
        if (!clientesSuscritos.contains(cliente)) {
            clientesSuscritos.add(cliente);
        }
    }

    public void eliminarCliente(Observador cliente) {
        clientesSuscritos.remove(cliente);
    }

    public void notificarClientes(String mensaje) {
        System.out.println("Notificando a los clientes...");
        for (Observador cliente : clientesSuscritos) {
            cliente.actualizar(mensaje);
        }
    }

    public void publicarProducto(String nombreProducto) {
        System.out.println("Nuevo producto publicado: " + nombreProducto);
        notificarClientes("Nuevo producto disponible: " + nombreProducto);
    }
}
