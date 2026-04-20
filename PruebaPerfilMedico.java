import java.util.Scanner;
public class PruebaPerfilMedico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("***SISTEMA DE REGISTRO MÉDICO***");
        System.out.print("Ingrese el primer nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese el apellido: ");
        String apellido = sc.nextLine();
        System.out.print("Ingrese el sexo (M / F): ");
        String sexo = sc.nextLine();
        System.out.print("Ingrese el día de nacimiento: ");
        int dia = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese el mes de nacimiento (número): ");
        int mes = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese el año de nacimiento: ");
        int anio = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese la altura en centímetros (ej. 175): ");
        double altura = Double.parseDouble(sc.nextLine());
        System.out.print("Ingrese el peso en kilogramos (ej. 70.5): ");
        double peso = Double.parseDouble(sc.nextLine());

        PerfilMedico paciente = new PerfilMedico(nombre, apellido, sexo, dia, mes, anio, altura, peso);

        System.out.println("***PERFIL MÉDICO DEL PACIENTE***");
        System.out.println("Nombre completo: " + paciente.getNombre() + " " + paciente.getApellido());
        System.out.println("Sexo: " + paciente.getSexo());
        System.out.println("Fecha de Nacimiento: " + paciente.getDiaNacimiento() + "/" + paciente.getMesNacimiento() + "/" + paciente.getAnioNacimiento());
        System.out.println("Altura: " + paciente.getAlturaCm() + " cm");
        System.out.println("Peso: " + paciente.getPesoKg() + " kg");
        System.out.println("Edad actual: " + paciente.calcularEdad() + " años");

        System.out.println("\n***MÉTRICAS DE SALUD Y FITNESS***");
        System.out.println("Frecuencia Cardíaca Máxima: " + paciente.calcularFrecuenciaMaxima() + " latidos por minuto");
        System.out.println("Rango Cardíaco de Entrenamiento (50% - 85%): " + paciente.calcularFrecuenciaEsperada());

        System.out.println("Índice de Masa Corporal (BMI): " + String.format("%.1f", paciente.calcularBMI()));

        System.out.println("\n***TABLA DE REFERENCIA DE BMI***");
        System.out.println("Bajo peso:\tmenos de 18.5");
        System.out.println("Normal:\t\tentre 18.5 y 24.9");
        System.out.println("Sobrepeso:\tentre 25 y 29.9");
        System.out.println("Obeso:\t\t30 o más");

        sc.close();
    }
}