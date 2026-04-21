import java.util.Scanner;

public class LeerEnteroRecursivo {

    public static Integer leerEntero() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        String entrada = sc.nextLine();

        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Error: no es válido.");
            return leerEntero(); // llamada recursiva
        }
    }
}