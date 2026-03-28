import java.io.*;

public class EscribirFichero {
    public static void main(String[] args) {
        // Try-with-resources (Java 7+) - automatically closes resources
        try (PrintWriter pw = new PrintWriter(
                new FileWriter("C:\\directorioArchivo\\archivo.txt"))) {
            
            for (int i = 0; i < 10; i++) {
                pw.println("Linea " + i);
            }
            
            // pw.flush(); // Optional - println automatically flushes for PrintWriter
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}