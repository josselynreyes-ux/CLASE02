import java.util.Scanner;

public class todito {
    public static void main(String[] args) {

        Scanner inicio = new Scanner(System.in);

        String a = "josselyn";
        String b = "reyes";

        System.out.println("elija el ejercicio a ver");
        System.out.println("1. while");
        System.out.println("2. if");
        System.out.println("3. for");
        System.out.println("ingrese la opcion: ");
        int opcion = inicio.nextInt();

        switch (opcion){
            case 1:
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
            case 2:
                System.out.println("Ingrese el usuario: ");
                String usuario = inicio.nextLine();

                System.out.println("Ingrese la contraseña: ");
                String contraseña = inicio.nextLine();

                if(usuario.equals(a) && contraseña.equals(b)) {
                    System.out.println("Bienvenido al sistema.");
                }else{
                    System.out.println("No bienvenido al sistema.");
                }
            case 3:

                Scanner numero = new Scanner(System.in);

                System.out.println("+++ TABLA DE MULTIPLICAR +++");

                System.out.println("Ingresa un numero: ");
                int num1 = numero.nextInt();

                for (int i = 1; i <= 10; i++) {
                    System.out.println("La multiplicacion de "+ i + "x"+ num1 + "=" + num1*i);
                }


        }

    }
}
