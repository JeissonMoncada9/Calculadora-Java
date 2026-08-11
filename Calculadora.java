import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner operacion = new Scanner(System.in);

        int numero1, numero2, suma, resta, mult, div, resto, opcion;

        System.out.println("==== CALCULADORA ====");
        System.out.println("Escribe dos numeros para operar: ");
        
        numero1 = operacion.nextInt();
        System.out.println("Numero 1: "+numero1);

        numero2 = operacion.nextInt();
        System.out.println("Numero 2: "+numero2);

        suma = numero1 + numero2;
        resta = numero1 - numero2;
        mult = numero1 * numero2;
        div = numero1 / numero2; 
        resto = numero1 % numero2; 

        System.out.println("== SELECCIONA UNA OPERACION ==");
        System.out.println("\n1. SUMA\n 2. RESTA\n 3. MULTIPLICACION\n 4. DIVISION\n 5. MODULO");

        opcion = operacion.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("el resultado de la suma es" +suma);
                break;
            case 2:
                System.out.println("El resultado de la resta es: "+resta);
                break;
            case 3: 
                System.out.println("El resulado de la multiplicacion es: "+mult);
                break;
            case 4: 
                System.out.println("El resultado de la división es: "+div);
                break;
            case 5: 
                System.out.println("El resultado del modulo/ resto es: "+resto);
                break;
            default:
                System.out.println("ERROR SELECCIONA UNA DE LAS OPCIONES DENTRO DEL 1- 5");
                break;
        }
        operacion.close();
    }
    
}
