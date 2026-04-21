import java.util.Scanner;

public class LeerEnteroThrows {

    public static Integer leerEntero() throws NumberFormatException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        String entrada = sc.nextLine();

        return Integer.parseInt(entrada); // lanza excepción si falla
    }

    public static void main(String[] args) {
        boolean correcto = false;

        while (!correcto) {
            try {
                int num = leerEntero();
                System.out.println("Número: " + num);
                correcto = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un entero válido.");
            }
        }
    }
}