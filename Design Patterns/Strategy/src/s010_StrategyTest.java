public class s010_StrategyTest {
	public static void main(String[] args) {
		GestorPrestamos normal =
		new GestorPrestamos(new PrestamoNormal());
		GestorPrestamos especial =
		new GestorPrestamos(new PrestamoEspecial());
		normal.mostrarDuracion();
		especial.mostrarDuracion();
		}
}
