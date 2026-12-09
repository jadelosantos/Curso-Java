package s048_FactoryMethod;

public class FabricaVehiculos {
    public static Vehiculo crear(String tipo){
        switch (tipo.toLowerCase()){
            case "Coche" : return new Coche();
            case "Moto" : return new Moto();
            case "Camion" : return new Camion();
            default: throw new IllegalArgumentException("Tipo de Vehiculo desconocido");
        }
    }
}
