package s051_Patron_Observer;// El patrón Observer permite que un objeto notifique automáticamente a otros cuando ocurre uncambio

public class Cliente implements Observador {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("Cliente: " + nombre);
        System.out.println("Notificación: " + mensaje);
    }
}

