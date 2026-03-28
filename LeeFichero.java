import java.io.*;

class LeeFichero {
    public static void main(String[] arg) {
        // Try-with-resources (Java 7+) - automatically closes resources
        try (BufferedReader buffer = new BufferedReader(
                new FileReader("C:\\directorioArchivo\\archivo.txt"))) {
            
            String linea;
            while ((linea = buffer.readLine()) != null) {
                System.out.println(linea);
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}