package salarios;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        // pedimos los datos de la empresa
        String nombreEmpresa = JOptionPane.showInputDialog("Ingrese el nombre de la empresa:");
        Empresa miEmpresa = new Empresa(nombreEmpresa);

        // preguntar cuantos empleados se van a registrar
        String numEmpleadosStr = JOptionPane.showInputDialog("¿Cuántos empleados va a registrar en " + nombreEmpresa + "?");
        int numEmpleados = Integer.parseInt(numEmpleadosStr);

        // ciclo para registrar cada empleado
        for (int i = 0; i < numEmpleados; i++) {
            String nombreEmp = JOptionPane.showInputDialog("Nombre del empleado #" + (i + 1) + ":");

            String salarioStr = JOptionPane.showInputDialog("Salario base de " + nombreEmp + ":");
            double salarioBase = Double.parseDouble(salarioStr); // convertimos a double

            Empleado emp = new Empleado(nombreEmp, salarioBase);
            miEmpresa.agregarEmpleado(emp);

            // armar el mensaje de detalle de este empleado
            String mensajeEmpleado = "--- Detalles de " + emp.nombre + " ---\n" +
                    "Salario base: $" + emp.salarioBase + "\n" +
                    "Bono (10%): $" + emp.calcularBono() + "\n" +
                    "Salario total: $" + emp.calcularSalarioTotal() + "\n\n";

            // evaluar la condición del descuento
            if (emp.aplicaDescuento()) {
                mensajeEmpleado += "Aviso: Se le aplica descuento (Gana más de 400).";
            } else {
                mensajeEmpleado += "Aviso: NO se le aplica descuento.";
            }

            JOptionPane.showMessageDialog(null, mensajeEmpleado, "Info de " + emp.nombre, JOptionPane.INFORMATION_MESSAGE);
        }

        // mostramos el total del reto de la empresa al final
        String resumenEmpresa = "--- Resumen de la Empresa " + miEmpresa.nombreEmpresa + " ---\n" +
                "Total de empleados: " + numEmpleados + "\n" +
                "Total a pagar en planilla: $" + miEmpresa.calcularTotalSalarios();

        JOptionPane.showMessageDialog(null, resumenEmpresa, "Planilla Total", JOptionPane.WARNING_MESSAGE);
    }
}
