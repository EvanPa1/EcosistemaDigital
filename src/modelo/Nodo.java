package modelo;

public class Nodo {
    String nombre;
    String tipo; // planta, herbívoro, carnívoro
    int energia;
    Nodo siguiente;

    public Nodo(String nombre, String tipo, int energia) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.energia = energia;
        this.siguiente = null;
    }
}
