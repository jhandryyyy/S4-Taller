import java.util.Scanner;

public class PruebaFecha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mes, dia, anio;
        System.out.print("Ingrese el mes: ");
        mes = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese el día: ");
        dia = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese el año: ");
        anio = Integer.parseInt(sc.nextLine());

        Fecha miFecha = new Fecha(mes, dia, anio);

        System.out.print("\nLa fecha actual es: ");
        miFecha.mostrarFecha();

        System.out.println("\nCambiando los valores de la fecha...");

        System.out.print("Ingrese el nuevo mes: ");
        miFecha.setMes(Integer.parseInt(sc.nextLine()));
        System.out.print("Ingrese el nuevo día: ");
        miFecha.setDia(Integer.parseInt(sc.nextLine()));
        System.out.print("Ingrese el nuevo año: ");
        miFecha.setAño(Integer.parseInt(sc.nextLine()));

        System.out.print("\nLa nueva fecha es: ");
        miFecha.mostrarFecha();

        sc.close();
    }
}