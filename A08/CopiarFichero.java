import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CopiarFichero {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre del fichero: ");
        String nombre = sc.nextLine();

        String copia = "copia_de_" + nombre;

        try (FileReader fr = new FileReader(nombre);
             FileWriter fw = new FileWriter(copia)) {

            int c;
            while ((c = fr.read()) != -1) {
                fw.write(c);
            }

            System.out.println("Fichero copiado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al copiar el fichero.");
        }
    }
}