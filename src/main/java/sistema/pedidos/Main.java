package sistema.pedidos;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // pedimos el nombre del cliente con una ventana
        String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        Cliente cliente = new Cliente(nombreCliente);
        Tienda tienda = new Tienda();

        // los detalles del producto
        String producto = JOptionPane.showInputDialog("¿Qué producto desea comprar?");

        // convertimos el texto a número entero para la cantidad
        String cantidadStr = JOptionPane.showInputDialog("Ingrese la cantidad de " + producto + ":");
        int cantidad = Integer.parseInt(cantidadStr);


        cliente.realizarPedido(tienda, producto, cantidad);
    }
}