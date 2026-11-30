public class Main {
    static void main() {
        System.out.println("==================");
        System.out.println("SISTEMA DE GESTION");
        System.out.println("==================");
        System.out.println();
        Academia java = new Academia("Java Formacion");
        Alumno ana = new Alumno("Ana",22);
        Alumno pedro = new Alumno("pedro",25);
        java.añadirAlumno(ana);
        java.añadirAlumno(pedro);
        Academia web = new Academia("Desarrollo Web");
        Alumno laura = new Alumno("Laura",20);
        Alumno carlos = new Alumno("Carlos",28);
        web.añadirAlumno(laura);
        web.añadirAlumno(carlos);
        java.mostrarAlumnos();
        System.out.println();
        web.mostrarAlumnos();
        System.out.println();
        System.out.println("==================");
        System.out.println("Aplicacion Finalizada");
        System.out.println("==================");
    }
}
