import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa tu nombre");
        String nombre =sc.nextLine();
        System.out.println("horas trabajdas");
        int horas=sc.nextInt();
        System.out.println("Ingresa pago por horas:");
        int pago = sc.nextInt();
        int salario = horas*pago;
        double isr= salario*.10 ;
        double bruto=salario-isr;
        System.out.println("Nombre:"+nombre);
        System.out.println("Salario:"+salario);
        System.out.println("ISR:"+isr);
        System.out.println("Salario bruto:"+bruto);


        if (salario>10000 && salario<12000){
            System.out.println("muy bien ");
        }

    }
}