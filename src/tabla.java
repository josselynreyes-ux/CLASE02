import java.util.Scanner;

public class tabla {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);

        System.out.println("+++ TABLA DE MULTIPLICAR +++");

        System.out.println("Ingresa un numero: ");
        int num1 = numero.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println("La multiplicacion de "+ i + "x"+ num1 + "=" + num1*i);
        }
    }
}
