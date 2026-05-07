//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Ingresa el nombre completo del empleado");
        String nombre = sc.nextLine();

        System.out.println("Ingresa las horas trabajadas");
        int horas = sc.nextInt();

        System.out.println("Ingresa el pago por hora");
        double pagohora = sc.nextDouble();

        System.out.println("Tu nombre es " + nombre);

        double salariobruto = horas * pagohora;
        System.out.println("Tu salario bruto es es " + salariobruto);

        double isr = salariobruto * 0.10;
        double salariofinal = salariobruto - isr;
        System.out.println("Tu ISR es de: " +isr);

        System.out.println("Tu salario final es: " + salariofinal);

        if (salariofinal >12000){
            System.out.println("Eres un empleado con ingresos altos");
        }



    }
}

