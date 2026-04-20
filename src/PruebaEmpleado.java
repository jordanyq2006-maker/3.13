import javax.swing.*;
public class PruebaEmpleado {
    public static void main(String[] args) {

        Empleado e1 = crearEmpleadoDesdeInput("uno");
        Empleado e2 = crearEmpleadoDesdeInput("dos");

        String reporte = "SALARIOS ANUALES INICIALES:\n" +
                e1.getNombre() + ": " + e1.obtenerSalarioAnual() + "\n" +
                e2.getNombre() + ": " + e2.obtenerSalarioAnual();
        JOptionPane.showMessageDialog(null, reporte);

        // 2. Dar aumento del 10%
        e1.Aumento(10);
        e2.Aumento(10);

        String reporteAumento = "SALARIOS CON AUMENTO:\n" +
                e1.getNombre() + ":" + e1.obtenerSalarioAnual() + "\n" +
                e2.getNombre() + ":" + e2.obtenerSalarioAnual();
        JOptionPane.showMessageDialog(null, reporteAumento);
    }

    public static Empleado crearEmpleadoDesdeInput(String orden) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del empleado " + orden);
        String apellido = JOptionPane.showInputDialog("Ingrese el apellido del empleado " + orden);
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el salario mensual"));
        return new Empleado(nombre, apellido, salario);
    }
}