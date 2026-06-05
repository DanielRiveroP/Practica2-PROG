package net.salesianos.jugador;

public class Jugador {
    private String nombre;
    private String categoria;

    public Jugador(String nombre, String categoria) {
        this.nombre = nombre;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Jugador [Nombre=" + nombre + ", Categoría=" + categoria + "]";
    }
}