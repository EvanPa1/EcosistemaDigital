package modelo;
import java.util.*;
import java.util.*;

class Especie {
    String nombre;
    String tipo;
    int poblacion;

    Especie(String nombre, String tipo, int poblacion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.poblacion = poblacion;
    }
}

public class Ecosistema {
    private final List<Especie> especies = new ArrayList<>();
    private final Random random = new Random();

    public void agregar(String nombre, String tipo, int poblacion) {
        especies.add(new Especie(nombre, tipo, poblacion));
    }

    public void mostrarTabla() {
        System.out.println("\n=== Estado actual del ecosistema ===");
        System.out.printf("%-15s %-12s %-12s%n", "Especie", "Tipo", "Población");
        for (Especie e : especies) {
            System.out.printf("%-15s %-12s %-12d%n", e.nombre, e.tipo, e.poblacion);
        }
    }

    public void simularCiclo() {
        for (Especie e : especies) {
            switch (e.tipo) {
                case "planta" -> {
                    e.poblacion += random.nextInt(8) - 2; // crecimiento natural
                    e.poblacion = Math.max(e.poblacion, 0);
                }
                case "herbívoro" -> {
                    int plantas = contarTipo("planta");
                    if (plantas > 20) {
                        e.poblacion += random.nextInt(4); // buena comida
                    } else {
                        e.poblacion -= random.nextInt(5); // escasez
                    }
                    e.poblacion = Math.max(e.poblacion, 0);
                }
                case "carnívoro" -> {
                    int herb = contarTipo("herbívoro");
                    if (herb > 10) {
                        e.poblacion += random.nextInt(2);
                    } else {
                        e.poblacion -= random.nextInt(3);
                    }
                    e.poblacion = Math.max(e.poblacion, 0);
                }
            }
        }
    }

    private int contarTipo(String tipo) {
        int total = 0;
        for (Especie e : especies) {
            if (e.tipo.equals(tipo)) total += e.poblacion;
        }
        return total;
    }

    public Map<String, Integer> obtenerDatosEspecies() {
        Map<String, Integer> datos = new LinkedHashMap<>();
        for (Especie e : especies) {
            datos.put(e.nombre, e.poblacion);
        }
        return datos;
    }

    public void explicarConcepto() {
        System.out.println("""
                🌱 ENERGÍA EN EL ECOSISTEMA:
                Cada especie representa un grupo de organismos.
                - Las plantas producen su propia energía y son la base del ecosistema.
                - Los herbívoros dependen de las plantas para sobrevivir.
                - Los carnívoros dependen de los herbívoros.
                Si un nivel se extingue, los demás pueden colapsar.
                """);
    }
}
