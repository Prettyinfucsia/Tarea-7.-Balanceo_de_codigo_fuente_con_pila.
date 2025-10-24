package fes.aragon.modelo;
import java.util.Scanner;

public class Menu {

    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        Balanceo verificador = new Balanceo();
        int opcion;

        do {
            System.out.println("\n=== VERIFICACIÓN DE BALANCEO ===");
            System.out.println("1. Verificar balanceo de código Java ");
            System.out.println("2. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\nIntroduce tu código Java: ");
                    StringBuilder codigo = new StringBuilder();
                    String linea;

                    while (!(linea = sc.nextLine()).isEmpty()) {
                        codigo.append(linea).append("\n");
                    }

                    if (verificador.estaBalanceado(codigo.toString())) {
                        System.out.println("✅ El código está correctamente balanceado.");
                    } else {
                        System.out.println("❌ El código NO está balanceado.");
                    }
                    break;

                case 2:
                    System.out.println("\n👋 Programa finalizado. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("⚠️ Opción no válida, intenta de nuevo.");
            }

        } while (opcion != 2);

        sc.close();
    }
}
