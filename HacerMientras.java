import java.util.Scanner;

public class HacerMientras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char opcion;

        do {
            System.out.println("MENU PRINCIPAL");
            System.out.println("Ingresa 1 para calcular el area de un Triangulo");
            System.out.println("Ingresa 2 para calcular el area de un Cuadrado");
            System.out.println("Ingresa 3 para calcular el area de un Trapecio");
            System.out.println("Ingresa s para salir");

            opcion = sc.next().charAt(0); 

            switch (opcion) {

                case '1': {
                    System.out.println("Ingresa la base");
                    double base = sc.nextDouble();
                    System.out.println("Ingresa la altura");
                    double altura = sc.nextDouble();
                    System.out.println("El area del triangulo es: " + ((base * altura) / 2));
                    break;
                }

                case '2': {
                    System.out.println("Ingresa la base");
                    double base = sc.nextDouble();
                    System.out.println("Ingresa la altura");
                    double altura = sc.nextDouble();
                    System.out.println("El area del cuadrado es: " + (base * altura));
                    break;
                }

                case '3': {
                    System.out.println("Ingresa la base menor");
                    double baseMenor = sc.nextDouble();
                    System.out.println("Ingresa la base mayor");
                    double baseMayor = sc.nextDouble();
                    System.out.println("Ingresa la altura");
                    double altura = sc.nextDouble();
                    System.out.println("El area del trapecio es: " +
                            ((baseMenor + baseMayor) * altura) / 2);
                    break;
                }

                case 's':
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 's');

    }
}
