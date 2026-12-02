public class TestSingleton {
    static void main() {
        s004_Singleton c1 = s004_Singleton.getInstancia();
        s004_Singleton c2 = s004_Singleton.getInstancia();

        c1.mostrarMensaje();
        System.out.println(c1 == c2);
    }
}
