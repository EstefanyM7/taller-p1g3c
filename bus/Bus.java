package bus;

import java.util.*;

public class Bus {
    private int gye = 0, cuenca = 0, loja = 0;
    private double totalRecaudado = 0;

    //Cola para el registro de pasajeros (Orden de llegada)
    private Queue<String> colaPasajeros = new LinkedList<>();

    //Pila para el historial de ventas (Última venta arriba)
    private Stack<String> historialVentas = new Stack<>();

    //Cola de Prioridad para priorizar a quienes compran más boletos
    private PriorityQueue<Ticket> prioridadVentas = new PriorityQueue<>(
            Comparator.comparingInt(Ticket::getCantidad).reversed()
    );

    // Clase para cola de pprioridad
    public static class Ticket {
        String nombre;
        int cantidad;
        public Ticket(String n, int c) { this.nombre = n; this.cantidad = c; }
        public int getCantidad() { return cantidad; }
    }

    public boolean validarBoletos(int n) {
        return n > 0 && n <= 5;
    }

    public boolean hayEspacio(String ruta, int n) {
        if (ruta.equals("QUITO - GUAYAQUIL")) return (gye + n) <= 20;
        if (ruta.equals("QUITO - CUENCA")) return (cuenca + n) <= 20;
        if (ruta.equals("QUITO - LOJA")) return (loja + n) <= 20;
        return false;
    }

    public double comprar(String ruta, int n, String nombrePasajero) {
        double precio = 0;
        if (ruta.equals("QUITO - GUAYAQUIL")) { gye += n; precio = 10.50; }
        else if (ruta.equals("QUITO - CUENCA")) { cuenca += n; precio = 12.75; }
        else if (ruta.equals("QUITO - LOJA")) { loja += n; precio = 15.00; }

        double total = n * precio;
        totalRecaudado += total;


        String registro = "Pasajero: " + nombrePasajero + " | " + ruta + " | Total: $" + total;
        colaPasajeros.add(nombrePasajero); // Cola
        historialVentas.push(registro);    // Pila
        prioridadVentas.add(new Ticket(nombrePasajero, n)); // Prioridad

        return total;
    }

    public int getVendidos(String ruta) {
        if (ruta.equals("QUITO - GUAYAQUIL")) return gye;
        if (ruta.equals("QUITO - CUENCA")) return cuenca;
        if (ruta.equals("QUITO - LOJA")) return loja;
        return 0;
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }
}