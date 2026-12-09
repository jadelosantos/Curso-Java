package s050_Patron_Strategy;// El patrón Strategy permite definir varios algoritmos intercambiables y elegir cuál utilizar sin tener que modificar el código principal

class MovimientoCorrer implements EstrategiaMovimiento {

	@Override
	public int mover() {
		return 2;
	}
}

