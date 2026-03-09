import java.util.ArrayList;

public class Parqueadero {

    private ArrayList<Vehiculo> vehiculos;

    public Parqueadero() {
        vehiculos = new ArrayList<>();
    }

    public void registrarEntrada(Vehiculo v) {
        vehiculos.add(v);
        System.out.println("Vehículo ingresado: " + v.getPlaca());
    }

    public void registrarSalida(String placa) {

        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equals(placa)) {
                vehiculos.remove(v);
                System.out.println("Vehículo salió: " + placa);
                return;
            }
        }

        System.out.println("Vehículo no encontrado.");
    }

    public void mostrarVehiculos() {
        for (Vehiculo v : vehiculos) {
            v.mostrarVehiculo();
        }
    }
}