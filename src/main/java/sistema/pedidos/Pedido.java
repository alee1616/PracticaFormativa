package sistema.pedidos;

import javax.swing.JOptionPane; // Importante

public class Pedido {
    Cliente cliente;
    String producto;
    int cantidad;

    public Pedido(Cliente cliente, String producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public void mostrarDetalle() {
        // el texto en una sola variable
        String mensaje = "--- Detalles del Pedido ---\n" +
                "Cliente: " + cliente.nombre + "\n" +
                "Producto: " + producto + "\n" +
                "Cantidad: " + cantidad;

        // ventana
        JOptionPane.showMessageDialog(null, mensaje);
    }
}