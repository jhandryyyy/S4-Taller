public class Factura {

    private String NumeroPiezas;
    private String DescripcionPiezas;
    private int cantidad;
    private double precioArticulo;

    public Factura(String NumeroPiezas, String DescripcionPiezas, int cantidad, double precioArticulo){
        this.NumeroPiezas = NumeroPiezas;
        this.DescripcionPiezas = DescripcionPiezas;
        Setcantidad(cantidad);
        SetprecioArticulo(precioArticulo);
    }
    public String GetNumeroPiezas(){return NumeroPiezas;}
    public void SetNumeroPiezas(String NumeroPiezas){this.NumeroPiezas = NumeroPiezas;}
    public String GetDescripcionPiezas(){return DescripcionPiezas;}
    public void SetDescripcionPiezas(String DescripcionPiezas){this.DescripcionPiezas = DescripcionPiezas;}
    public int Getcantidad(){return cantidad;}
    public void Setcantidad(int cantidad){
        if (cantidad > 0)
            this.cantidad = cantidad;
        else {
            this.cantidad = 0;
        }
    }
    public double GetprecioArticulo(){return precioArticulo;}
    public void SetprecioArticulo(double precioArticulo){
        if (precioArticulo > 0)
            this.precioArticulo = precioArticulo;
        else {
            this.precioArticulo = 0;
        }
    }
    public double obtenerMontoFactura(){
        return cantidad * precioArticulo;
    }
}
