package s048_FactoryMethod;

public class MainVehiculo {
    static void main() {
        Vehiculo vehiculo1 = FabricaVehiculos.crear("coche");
        Vehiculo vehiculo2 = FabricaVehiculos.crear("coche");
        Vehiculo vehiculo3 = FabricaVehiculos.crear("coche");

        vehiculo1.mostrarInformacion();
        vehiculo2.mostrarInformacion();
        vehiculo3.mostrarInformacion();
    }
}
