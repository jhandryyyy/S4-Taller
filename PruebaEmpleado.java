import javax.swing.JOptionPane;
public class PruebaEmpleado {
    public static void main(String[] args) {
        String nombre1 = JOptionPane.showInputDialog("REGISTRO EMPLEADO 1\n\nIngrese el primer nombre:");
        String apellido1 = JOptionPane.showInputDialog("REGISTRO EMPLEADO 1\n\nIngrese el apellido:");
        double salario1 = Double.parseDouble(JOptionPane.showInputDialog("REGISTRO EMPLEADO 1\n\nIngrese el salario mensual:"));

        Empleado empleado1 = new Empleado(nombre1, apellido1, salario1);

        String nombre2 = JOptionPane.showInputDialog("REGISTRO EMPLEADO 2\n\nIngrese el primer nombre:");
        String apellido2 = JOptionPane.showInputDialog("REGISTRO EMPLEADO 2\n\nIngrese el apellido:");
        double salario2 = Double.parseDouble(JOptionPane.showInputDialog("REGISTRO EMPLEADO 2\n\nIngrese el salario mensual:"));

        Empleado empleado2 = new Empleado(nombre2, apellido2, salario2);

        String mensajeOriginal = "***SALARIOS ANUALES ORIGINALES***\n\n" +
                empleado1.getPrimerNombre() + " " + empleado1.getApellidoPaterno() +
                "  Anual: $" + empleado1.obtenerSalarioAnual() + "\n" +
                empleado2.getPrimerNombre() + " " + empleado2.getApellidoPaterno() +
                "  Anual: $" + empleado2.obtenerSalarioAnual();

        JOptionPane.showMessageDialog(null, mensajeOriginal);

        empleado1.darAumento();
        empleado2.darAumento();

        JOptionPane.showMessageDialog(null, "Se ha procesado un aumento del 10% para ambos empleados");

        String mensajeNuevo = "***NUEVOS SALARIOS ANUALES***\n\n" +
                empleado1.getPrimerNombre() + " " + empleado1.getApellidoPaterno() +
                "  Nuevo Anual: $" + empleado1.obtenerSalarioAnual() + "\n" +
                empleado2.getPrimerNombre() + " " + empleado2.getApellidoPaterno() +
                "  Nuevo Anual: $" + empleado2.obtenerSalarioAnual();

        JOptionPane.showMessageDialog(null, mensajeNuevo);
    }
}