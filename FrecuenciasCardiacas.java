public class FrecuenciasCardiacas {
    private String nombre;
    private String apellido;
    private int mesNacimiento;
    private int diaNacimiento;
    private int anioNacimiento;

    public FrecuenciasCardiacas(String nombre, String apellido, int mes, int dia, int anio){
        this.nombre = nombre;
        this.apellido = apellido;
        this.mesNacimiento = mes;
        this.diaNacimiento = dia;
        this.anioNacimiento = anio;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getMesNacimiento() {
        return mesNacimiento;
    }
    public void setMesNacimiento(int mesNacimiento) {
        this.mesNacimiento = mesNacimiento;
    }

    public int getDiaNacimiento() {
        return diaNacimiento;
    }
    public void setDiaNacimiento(int diaNacimiento) {
        this.diaNacimiento = diaNacimiento;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }
    public void setAnioNacimiento(int anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }

    public int CalcularEdad(){
        return 2026 - anioNacimiento;
    }
    public int CalcularFrecuenciaMaxima(){
            return 220 - CalcularEdad();
    }

    public String CalcularFrecuenciaEsperada(){
        int maxima = CalcularFrecuenciaMaxima();
        double rangoMinimo = maxima * 0.50;
        double rangoMaximo = maxima * 0.85;

        return rangoMinimo + " hasta " + rangoMaximo + " latidos por minuto";
    }
}
