package avaliacao09;

import java.util.Scanner;

public class avaliaca_questao02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //solicitar a temperatura em celsius
        System.out.println("digite a temperatura:");
        double celsius = scanner.nextDouble();

        //realize as conversoes
        double fahrenheit = ( celsius * 9 /5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("\nResultado da conversao: ");
        System.out.println("Temperatura em celsius: " +  celsius + " c");
        System.out.println("Temperatura em fahrenheit : "+ fahrenheit + " F");
        System.out.println("Temperatura em kelvin: " + kelvin + " K");
    }
}
