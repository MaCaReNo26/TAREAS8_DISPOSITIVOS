
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Dispositivo> lista = new ArrayList<>();
        int opc = 0;

        do {
            System.out.println("\n--------|| SISTEMA DE DISPOSITIVOS ||--------");
            System.out.println("1. Registrar Laptop");
            System.out.println("2. Registrar Telefono");
            System.out.println("3. Mostrar todos los dispositivos");
            System.out.println("4. Salir");
            System.out.print("Ingrese su opcion: ");
            opc = sc.nextInt();
            switch (opc) {
                case 1:
                    try {
                        System.out.print("Marca: ");
                        sc.nextLine();
                        String marca = sc.nextLine();
                        System.out.print("Modelo: ");
                        String modelo = sc.nextLine();
                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();
                        System.out.print("RAM (GB): ");
                        int ram = sc.nextInt();
                        System.out.print("Disco (GB): ");
                        int disco = sc.nextInt();
                        lista.add(new Laptop(marca, modelo, precio, ram, disco));
                        System.out.println("Laptop registrada correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }break;

                case 2:
                    try {
                        System.out.print("Marca: ");
                        sc.nextLine();
                        String marca = sc.nextLine();
                        System.out.print("Modelo: ");
                        String modelo = sc.nextLine();
                        System.out.print("Precio: ");
                        double precio = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Numero telefonico: ");
                        String numero = sc.nextLine();
                        System.out.print("Operador: ");
                        String operador = sc.nextLine();
                        lista.add(new Telefono(marca, modelo, precio, numero, operador));
                        System.out.println("Telefono registrado correctamente");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }break;
                case 3:
                    System.out.println("\n--------|| LISTA DE DISPOSITIVOS ||--------");
                    for (Dispositivo d : lista) {
                        System.out.println(d.mostrarInfo());
                    }break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("OPCION INVALIDA");
            }
        } while (opc != 4);
    }
}
