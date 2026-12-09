// El patrón Observer permite que un objeto notifique automáticamente a otros cuando ocurre uncambio

import java.util.ArrayList;
import java.util.List;

interface Observador {
void actualizar(String mensaje);
}

class Usuario implements Observador {
private String nombre;
public Usuario(String nombre) {
this.nombre = nombre;
}
@Override
public void actualizar(String mensaje) {
System.out.println(
nombre + " ha recibido: " + mensaje
);
}
}

class LibroObservable {
private String titulo;
private boolean disponible;
private List<Observador> observadores =
new ArrayList<>();
public LibroObservable(String titulo) {
this.titulo = titulo;
this.disponible = false;
}
public void suscribir(Observador observador) {
observadores.add(observador);
}
public void devolver() {
disponible = true;
for (Observador observador : observadores) {
observador.actualizar(
"El libro " + titulo + " está disponible."
);
}
}
public boolean estaDisponible() {
return disponible;
}
}

public class s007_Observer {

}
