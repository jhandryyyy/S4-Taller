import javax.swing.JOptionPane;
public class PruebaFactura {
    public static void main(String[] args) {

        String numero = JOptionPane.showInputDialog("Datos de la factura\n\nIngrese el número (código) de pieza:");
        String descripcion = JOptionPane.showInputDialog("Ingrese la descripción de la pieza:");
        int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad:"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio por artículo:"));

        Factura factura = new Factura(numero, descripcion, cantidad, precio);

        String mensajeFinal = "*** Datos de la Factura ***\n\n" +
                "Pieza: " + factura.GetNumeroPiezas() + " - " + factura.GetDescripcionPiezas() + "\n" +
                "Cantidad: " + factura.Getcantidad() + "\n" +
                "Precio Unitario: $" + factura.GetprecioArticulo() + "\n" +
                "Monto total a pagar: $" + factura.obtenerMontoFactura();

        JOptionPane.showMessageDialog(null, mensajeFinal);
    }
}