import java.util.Scanner;
public class PruebasFrecuencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre, apellido;
        int dia, mes, anio;
        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese el apellido: ");
        apellido = sc.nextLine();
        System.out.print("Ingrese su mes de nacimiento (en número): ");
        mes = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese su día de nacimiento: ");
        dia = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese su año de nacimiento: ");
        anio = Integer.parseInt(sc.nextLine());
        FrecuenciasCardiacas miCorazon = new FrecuenciasCardiacas(nombre, apellido, mes, dia, anio);

        System.out.println("\nSu nombre completo es: " + miCorazon.getNombre() + " " + miCorazon.getApellido());
        System.out.println("Edad actual: " + miCorazon.CalcularEdad() + " años");
        System.out.println("Frecuencia Máxima: " + miCorazon.CalcularFrecuenciaMaxima() + " bpm");
        System.out.println("Rango Esperado: " + miCorazon.CalcularFrecuenciaEsperada());

        sc.close();
    }
}