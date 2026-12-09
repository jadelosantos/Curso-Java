public class s008_ObserverTest {
	public static void main(String[] args) {
		LibroObservable libro =
		new LibroObservable("Don Quijote");
		Usuario ana = new Usuario("Ana");
		Usuario pedro = new Usuario("Pedro");
		libro.suscribir(ana);
		libro.suscribir(pedro);
		libro.devolver();
		}
}
