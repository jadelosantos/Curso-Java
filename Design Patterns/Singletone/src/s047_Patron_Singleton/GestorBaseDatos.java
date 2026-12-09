package s047_Patron_Singleton;

public class GestorBaseDatos {
    private static final GestorBaseDatos INSTANCIA = new GestorBaseDatos();

    private GestorBaseDatos() {
    }

    public static GestorBaseDatos getInstancia(){
        return INSTANCIA;
    }

    public void conectar(){
        System.out.println("Conexion con la base de datos establecida");
    }
    public void desconectar(){
        System.out.println("Conexion con la base de datos cerrada");
    }

    static void main() {
        GestorBaseDatos b1 =  GestorBaseDatos.getInstancia();
        GestorBaseDatos b2 =  GestorBaseDatos.getInstancia();

        b1.conectar();
        b2.desconectar();
        System.out.println(b1 == b2);
    }
}
