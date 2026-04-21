import java.io.FileWriter;
import java.io.IOException;

public class EscribirFichero {

    public static void main(String[] args) {
        FileWriter fw = null;

        try {
            fw = new FileWriter("texto.txt");

            String linea1 = "En un lugar de La Mancha,\n";
            for (int i = 0; i < linea1.length(); i++) {
                fw.write(linea1.charAt(i));
            }

            fw.close();

            // segunda línea con append
            fw = new FileWriter("texto.txt", true);
            fw.write("de cuyo nombre no quiero acordarme");

        } catch (IOException e) {
            System.out.println("Error al escribir.");
        } finally {
            try {
                if (fw != null) fw.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar.");
            }
        }
    }
}