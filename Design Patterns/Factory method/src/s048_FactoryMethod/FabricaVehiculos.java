package s048_FactoryMethod;

public class FabricaVehiculos {
    public static Vehiculo crear(String tipo){
        switch (tipo.toLowerCase()){
            case "coche" : return new Coche();
            case "moto" : return new Moto();
            case "camion" : return new Camion();
            default: throw new IllegalArgumentException("Tipo de Vehiculo desconocido");
        }
    }
}
