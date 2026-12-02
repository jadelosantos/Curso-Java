import java.util.Locale;

public class FabricaMateriales {
    public static MaterialBiblioteca crear(String tipo){
        switch (tipo.toLowerCase()){
            case "fisico" : return new LibroFisico();
            case "digital" : return new LibroDigital();
            default: throw new IllegalArgumentException("Tipo de material desconocido");
        }
    }
}
