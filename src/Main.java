import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //indice de masa corporal
        System.out.println("por favor ingrese su peso");
        double peso = scanner.nextDouble();
        System.out.println("por favior ingrese su altura");
        double altura = scanner.nextDouble();

        double IMC = peso /(altura * altura);
        System.out.println("tu IMC es: "+ IMC);
        int imcEntero = (int) IMC;
        System.out.println("tu IMC es: "+ imcEntero);

        //Comparador de edad

        System.out.println("por favor ingrese la edad de Pepito");
        int edad1 = scanner.nextInt();

        System.out.println("ingrese la edad de Juan");
        int edad2 = scanner.nextInt();

        if (edad1>edad2){
            System.out.println("Pepito es mayor  que juan");
        } else if (edad2 == edad1){
            System.out.println("Pepito y Juan tienen la misma edad");
        } else {
            System.out.println("Juan es mayor que Pepito ");
        }

        //Edades y evento
        System.out.println("para ingresar al evento necesitamos conocer su edad");
        System.out.println("por favor ingrese la edad de la primera persona");
        int persona1 = scanner.nextInt();
        System.out.println("por favor ingrese la edad de la segunda persona");
        int persona2 = scanner.nextInt();


        if (persona1 > 18 && persona2 > 18) {
            System.out.println("Ambas personas son mayores de 18 años");
        } else {
            System.out.println("No ambas son mayores de 18 años");
        }

        // Ambas menores de 30
        if (persona1 < 30 && persona2 < 30) {
            System.out.println("Ambas personas son menores de 30 años");
        } else {
            System.out.println("No ambas son menores de 30 años");
        }

        // Alguna mayor de 50
        if (persona1 > 50 || persona2 > 50) {
            System.out.println("Al menos una persona es mayor de 50 años");
        } else {
            System.out.println("Ninguna persona es mayor de 50 años");
        }

        scanner.close();
    }
}

    }
    }
