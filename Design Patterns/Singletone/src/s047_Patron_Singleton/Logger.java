package s047_Patron_Singleton;

public class Logger {
    private static final Logger INSTANCIA = new Logger();

    private Logger() {
    }

    public static Logger getInstancia(){
        return INSTANCIA;
    }

    public void  registrarInformacion(String mensaje){
        System.out.println("INFO: " +
                mensaje);
    }

    public void registrarError(String mensaje){
        System.out.println("ERROR: " +
                mensaje);
    }

    public void registrarAdvertenccia(String mensaje){
        System.out.println("WARNING: " +
                mensaje);
    }

    static void main() {
        Logger l1 =  Logger.getInstancia();
        Logger l2 =  Logger.getInstancia();

        l1.registrarInformacion("LOGGER inicializado");
        l2.registrarError("FALLO AL CONECTAR CON LA BASE DE DATOS");
        l1.registrarAdvertenccia("Hay una fallo ortografico en esta palabra");

    }
}
