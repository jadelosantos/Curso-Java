// El patrón Strategy permite definir varios algoritmos intercambiables y elegir cuál utilizar sin tener que modificar el código principal

interface PoliticaPrestamo {
	int calcularDiasPrestamo();
}

class PrestamoNormal implements PoliticaPrestamo {
	@Override
	public int calcularDiasPrestamo() {
		return 15;
	}
}

class PrestamoEspecial implements PoliticaPrestamo {
	@Override
	public int calcularDiasPrestamo() {
		return 30;
	}
}

class GestorPrestamos {
	private PoliticaPrestamo politica;

	public GestorPrestamos(PoliticaPrestamo politica) {
		this.politica = politica;
	}

	public void mostrarDuracion() {
		System.out.println("Días de préstamo: " + politica.calcularDiasPrestamo());
	}
}

public class s009_Strategy {

}
