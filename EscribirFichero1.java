import java.io.*;

public class EscribirFichero1 {
    public static void main(String[] args) {
        File fichero = null;
        FileWriter writer = null;
        PrintWriter pw = null;
        
        try {
            fichero = new File("C:\\directorioArchivo\\archivo.txt");
            writer = new FileWriter(fichero);
            pw = new PrintWriter(writer);
            
            for (int i = 0; i < 10; i++) {
                pw.println("Linea " + i);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                // Close the PrintWriter (which will also close the FileWriter)
                if (pw != null) {
                    pw.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}