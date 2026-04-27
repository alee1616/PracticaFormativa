package sistema.pedidos;

import javax.swing.JOptionPane;

public class Tienda {

    public void procesarPedido(Cliente cliente, String producto, int cantidad) {
        Pedido pedido = new Pedido(cliente, producto, cantidad);
        pedido.mostrarDetalle();

        // ventana de confirmación
        JOptionPane.showMessageDialog(null, "Pedido procesado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}