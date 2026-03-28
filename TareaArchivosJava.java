import java.io.*;
import java.util.Scanner;

public class TareaArchivosJava {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Ver información de archivo/directorio");
            System.out.println("2. Mostrar restaurantes con CP que empieza en 6");
            System.out.println("3. Añadir datos al CSV");
            System.out.println("4. Crear copia sin CP que empiecen en 6");
            System.out.println("5. Borrar archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    // ================= EJERCICIO 1 =================
    public static void ejercicio1() {
        System.out.print("Ingresa la ruta: ");
        String ruta = sc.nextLine();

        File archivo = new File(ruta);

        if (archivo.exists()) {
            System.out.println("EXISTE");

            if (archivo.isDirectory()) {
                System.out.println("Es un DIRECTORIO");
            } else {
                System.out.println("Es un FICHERO");
                System.out.println("Nombre: " + archivo.getName());
                System.out.println("Tamaño: " + archivo.length() + " bytes");
                System.out.println("Lectura: " + archivo.canRead());
                System.out.println("Escritura: " + archivo.canWrite());
            }
        } else {
            System.out.println("NO existe");
        }
    }

    // ================= EJERCICIO 2 =================
    public static void ejercicio2() {
        System.out.print("Ruta del CSV: ");
        String ruta = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                if (datos.length > 2) {
                    String cp = datos[2];

                    if (cp.startsWith("6")) {
                        System.out.println(linea);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= EJERCICIO 3 =================
    public static void ejercicio3() {
        System.out.print("Ruta del CSV: ");
        String ruta = sc.nextLine();

        try (FileWriter fw = new FileWriter(ruta, true)) {

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Dirección: ");
            String direccion = sc.nextLine();

            System.out.print("Código Postal: ");
            String cp = sc.nextLine();

            String nuevaLinea = nombre + "," + direccion + "," + cp + "\n";
            fw.write(nuevaLinea);

            System.out.println("Datos añadidos correctamente");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= EJERCICIO 4 =================
    public static void ejercicio4() {
        System.out.print("Ruta del CSV original: ");
        String origen = sc.nextLine();

        System.out.print("Ruta del nuevo CSV: ");
        String destino = sc.nextLine();

        try (
            BufferedReader br = new BufferedReader(new FileReader(origen));
            BufferedWriter bw = new BufferedWriter(new FileWriter(destino))
        ) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                if (datos.length > 2) {
                    String cp = datos[2];

                    if (!cp.startsWith("6")) {
                        bw.write(linea);
                        bw.newLine();
                    }
                }
            }

            System.out.println("Copia creada correctamente");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= EJERCICIO 5 =================
    public static void ejercicio5() {
        System.out.print("Ruta del archivo a eliminar: ");
        String ruta = sc.nextLine();

        File archivo = new File(ruta);

        if (archivo.exists()) {
            if (archivo.delete()) {
                System.out.println("Archivo eliminado");
            } else {
                System.out.println("No se pudo eliminar");
            }
        } else {
            System.out.println("El archivo no existe");
        }
    }
}