import java.util.Scanner;

public class LeerEntero {

    public static Integer leerEntero() {
        Scanner sc = new Scanner(System.in);
        Integer numero = null;

        while (numero == null) {
            System.out.print("Introduce un número entero: ");
            String entrada = sc.nextLine();

            try {
                numero = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: no es un número entero válido.");
            }
        }
        return numero;
    }
}