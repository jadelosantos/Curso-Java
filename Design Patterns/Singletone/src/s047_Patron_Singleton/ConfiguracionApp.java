package s047_Patron_Singleton;

public class ConfiguracionApp {
    private static final ConfiguracionApp INSTANCIA = new ConfiguracionApp();

    private ConfiguracionApp() {
    }

    public static ConfiguracionApp getInstancia(){
        return INSTANCIA;
    }

    public void mostrarConfiguracion(){
        System.out.println("Configuración general de la aplicación cargada\n" +
                "correctamente");
    }

    static void main() {
        ConfiguracionApp config1 =  ConfiguracionApp.getInstancia();
        ConfiguracionApp config2 =  ConfiguracionApp.getInstancia();

        config1.mostrarConfiguracion();
        System.out.println(config1 == config2);
    }
}
