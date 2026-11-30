public class Main {
    static void main() {
        Cliente cl1 = new Cliente("CARLOS", "CARLOS@gmail.com");
        Pedido pd1 = new Pedido(1,150,cl1);
        pd1.mostrarPedido();
    }
}
