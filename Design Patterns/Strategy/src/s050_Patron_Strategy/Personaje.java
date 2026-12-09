package s050_Patron_Strategy;

public class Personaje {
    private String nombre;
    private EstrategiaMovimiento em;

    public Personaje(String nombre) {
        this.nombre = nombre;
    }


    public void establecerMovimiento(EstrategiaMovimiento em){
        this.em = em;
    }

    public void realizarMovimiento(int opcion){
        switch (opcion){
            case 1 -> establecerMovimiento(new MovimientoCaminar());
            case 2 -> establecerMovimiento(new MovimientoCorrer());
            case 3 -> establecerMovimiento(new MovimientoVolar());
            default -> throw new IllegalArgumentException("Opción de movimiento desconocida: " + opcion);
        }
        System.out.println(nombre + " se mueve a velocidad " + em.mover());
    }
}
