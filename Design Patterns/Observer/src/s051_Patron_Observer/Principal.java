package s051_Patron_Observer;

public class Principal {
    public static void main(String[] args) {
        Tienda tienda = new Tienda("TechStore");
        Cliente ana = new Cliente("Ana");
        Cliente luis = new Cliente("Luis");
        Cliente marta = new Cliente("Marta");
        Cliente pedro = new Cliente("Pedro");

        tienda.suscribir(ana);
        tienda.suscribir(luis);
        tienda.suscribir(marta);
        tienda.suscribir(pedro);

        System.out.println("===============================");
        System.out.println("TIENDA " + tienda.getClass().getSimpleName().toUpperCase());
        System.out.println("===============================");

        tienda.publicarProducto("Portátil Gaming");
        tienda.publicarProducto("Teclado Mecánico");

        tienda.desuscribir(pedro);
        System.out.println("Pedro se ha dado de baja.");

        tienda.publicarProducto("Ratón Gaming");
    }
}
