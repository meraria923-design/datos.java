import java.util.Scanner;

public class Cola {

    static int limiteCola = 10;
    static int[] ArregloCola = new int[limiteCola];
    static int frente = 0;
    static int finalCola = -1;
    static Scanner entrada = new Scanner(System.in);

    public static boolean VerificarLleno() {
        return finalCola == limiteCola - 1;
    }

    public static boolean VerificarVacio() {
        return frente > finalCola;
    }

    public static void Insertar() {
        if (VerificarLleno()) {
            System.out.println("La cola está llena");
        } else {
            System.out.println("Ingresa un elemento:");
            int dato = entrada.nextInt();

            finalCola++;
            ArregloCola[finalCola] = dato;

            System.out.println("Elemento insertado correctamente");
        }
    }

    public static void Borrar() {
        if (VerificarVacio()) {
            System.out.println("La cola está vacía");
        } else {
            System.out.println("Elemento eliminado: " + ArregloCola[frente]);
            frente++;
        }
    }

    public static void Listar() {
        if (VerificarVacio()) {
            System.out.println("La cola está vacía");
        } else {
            System.out.println("Elementos de la cola:");

            for (int i = finalCola; i >= frente; i--) {
                System.out.print("[" + ArregloCola[i] + "]");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n--- MENU COLA ---");
            System.out.println("1. Insertar");
            System.out.println("2. Borrar");
            System.out.println("3. Listar");
            System.out.println("4. Salir");
            System.out.println("Selecciona una opción:");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    Insertar();
                    break;

                case 2:
                    Borrar();
                    break;

                case 3:
                    Listar();
                    break;

                case 4:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 4);
    }
}