package salarios;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    String nombreEmpresa;

    // usamos una lista para guardar a todos los empleadoss
    List<Empleado> empleados;

    public Empresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado emp) {
        empleados.add(emp);
    }

    // calcular total de salarios
    public double calcularTotalSalarios() {
        double total = 0;
        for (Empleado emp : empleados) {
            total += emp.calcularSalarioTotal(); // suma el salario total de cada uno
        }
        return total;
    }
}