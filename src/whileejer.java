import java.util.Scanner;

public class whileejer {

        public static void main(String[] args) {
            Scanner inicio = new Scanner(System.in);

            String a = "josselyn";
            String b = "reyes";


            while (true) {

                System.out.println("Ingrese el usuario: ");
                String usuario = inicio.nextLine();

                System.out.println("Ingrese la contraseña: ");
                String contrasena = inicio.nextLine();

                if (usuario.equals(a) && contrasena.equals(b)) {
                    System.out.println("Bienvenido al sistema.");
                    return;

                } else{
                System.out.println("No bienvenido al sistema. Intentalo de nuevo");
            }
        }
    }

}
