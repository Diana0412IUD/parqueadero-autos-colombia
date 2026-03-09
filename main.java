import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Parqueadero parqueadero = new Parqueadero();

        int opcion;

        do {

            System.out.println("===== PARQUEADERO AUTOS COLOMBIA =====");
            System.out.println("1. Registrar entrada");
            System.out.println("2. Registrar salida");
            System.out.println("3. Mostrar vehículos");
            System.out.println("4. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Placa:");
                    String placa = sc.nextLine();

                    System.out.println("Tipo:");
                    String tipo = sc.nextLine();

                    Vehiculo v = new Vehiculo(placa, tipo);
                    parqueadero.registrarEntrada(v);
                    break;

                case 2:
                    System.out.println("Placa a retirar:");
                    String placaSalida = sc.nextLine();
                    parqueadero.registrarSalida(placaSalida);
                    break;

                case 3:
                    parqueadero.mostrarVehiculos();
                    break;

            }

        } while (opcion != 4);

        sc.close();
    }
}