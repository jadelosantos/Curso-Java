public class s004_Singleton {
    private static final s004_Singleton INSTANCIA = new s004_Singleton();

    public s004_Singleton() {
    }

    public static s004_Singleton getInstancia(){
        return INSTANCIA;
    }

    public void mostrarMensaje(){
        System.out.println("Configuracion de bibilioteca");
    }
}
