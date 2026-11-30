import java.lang.reflect.Array;
import java.util.ArrayList;

public class Academia {
    private String nombre;
    private ArrayList<Alumno> alumnos = new ArrayList<>();

    public Academia(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Academia{");
        sb.append("ACADEMIA: ").append(nombre).append('\n');
        return sb.toString();
    }

    public void añadirAlumno(Alumno alumno){
        alumnos.add(alumno);
    }

    public void mostrarAlumnos(){
        alumnos.stream().forEach(System.out::println);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(ArrayList<Alumno> alumnos) {
        this.alumnos = alumnos;
    }
}
