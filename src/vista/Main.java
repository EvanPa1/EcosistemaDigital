package vista;
import modelo.Ecosistema;
import modelo.GraficoEcosistema;
import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Ecosistema eco = new Ecosistema();
        Scanner sc = new Scanner(System.in);
        GraficoEcosistema grafico = new GraficoEcosistema();
        JFrame ventana = GraficoEcosistema.crearVentana(grafico);
        int ciclo = 1;

        // Especies iniciales balanceadas
        eco.agregar("Planta1", "planta", 60);
        eco.agregar("Planta2", "planta", 60);
        eco.agregar("Herb1", "herbívoro", 40);
        eco.agregar("Herb2", "herbívoro", 35);
        eco.agregar("Carn1", "carnívoro", 25);
        eco.agregar("Carn2", "carnívoro", 20);

        eco.explicarConcepto();

        while (true) {
            System.out.println("""
                    
                    ==== MENÚ PRINCIPAL ====
                    1. Mostrar estado del ecosistema (tabla + gráfico)
                    2. Simular uno o varios ciclos
                    3. Agregar nueva especie
                    4. Salir
                    ========================
                    """);
            System.out.print("Elige una opción: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    eco.mostrarTabla();
                    final int cicloActual = ciclo;
                    SwingUtilities.invokeLater(() -> {
                        grafico.actualizarPorEspecie(eco.obtenerDatosEspecies(), cicloActual);
                    });
                    ventana.setVisible(true);
                }
                case 2 -> {
                    System.out.print("¿Cuántos ciclos quieres simular?: ");
                    int n = sc.nextInt();
                    for (int i = 0; i < n; i++) {
                        eco.simularCiclo();
                        ciclo++;
                    }
                    System.out.println("✅ Simulación completada (" + n + " ciclos).");

                    final int cicloActual = ciclo; 
                    SwingUtilities.invokeLater(() -> {
                        grafico.actualizarPorEspecie(eco.obtenerDatosEspecies(), cicloActual);
                    });
                }
                case 3 -> {
                    System.out.print("Nombre de la especie: ");
                    String nombre = sc.next();
                    System.out.print("Tipo (planta, herbívoro, carnívoro): ");
                    String tipo = sc.next().toLowerCase();
                    System.out.print("Cantidad inicial (ej. 20): ");
                    int cantidad = sc.nextInt();
                    eco.agregar(nombre, tipo, cantidad);
                    System.out.println("✅ Nueva especie añadida: " + nombre);
                }
                case 4 -> {
                    System.out.println("👋 Fin de la simulación.");
                    System.exit(0);
                }
                default -> System.out.println("Opción no válida.");
            }
        }
    }
}
