public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int diaNacimiento;
    private int mesNacimiento;
    private int anioNacimiento;
    private double alturaCm;
    private double pesoKg;

    public PerfilMedico(String nombre, String apellido, String sexo, int dia, int mes, int anio, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.diaNacimiento = dia;
        this.mesNacimiento = mes;
        this.anioNacimiento = anio;
        this.alturaCm = altura;
        this.pesoKg = peso;
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }

    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getApellido() { return apellido; }

    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getSexo() { return sexo; }

    public void setDiaNacimiento(int dia) { this.diaNacimiento = dia; }
    public int getDiaNacimiento() { return diaNacimiento; }

    public void setMesNacimiento(int mes) { this.mesNacimiento = mes; }
    public int getMesNacimiento() { return mesNacimiento; }

    public void setAnioNacimiento(int anio) { this.anioNacimiento = anio; }
    public int getAnioNacimiento() { return anioNacimiento; }

    public void setAlturaCm(double altura) { this.alturaCm = altura; }
    public double getAlturaCm() { return alturaCm; }

    public void setPesoKg(double peso) { this.pesoKg = peso; }
    public double getPesoKg() { return pesoKg; }


    public int calcularEdad() {
        return 2026 - anioNacimiento;
    }
    public int calcularFrecuenciaMaxima() {
        return 220 - calcularEdad();
    }

    public String calcularFrecuenciaEsperada() {
        int maxima = calcularFrecuenciaMaxima();
        double rangoMinimo = maxima * 0.50;
        double rangoMaximo = maxima * 0.85;
        return rangoMinimo + " - " + rangoMaximo + " bpm";
    }

    public double calcularBMI() {
        double alturaMetros = alturaCm / 100.0;
        return pesoKg / (alturaMetros * alturaMetros);
    }
}