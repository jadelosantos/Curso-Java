public class Pedido {
    private int numeroPedido;
    private double importe;
    private Cliente cliente;

    public Pedido(int numeroPedido, double importe, Cliente cliente) {
        this.numeroPedido = numeroPedido;
        this.importe = importe;
        this.cliente = cliente;
    }


    public void mostrarPedido(){
        System.out.println("=====  INFORMAN DEL PEDIDO =====");
        System.out.println("Numero de pedido: " + numeroPedido);
        System.out.println("Importe: " + importe + " euros");
        System.out.println("=====  DATOS DEL CLIENTE: =====");
        cliente.mostrarDatos();
    }
}
