import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner operacion = new Scanner(System.in);

        //varuiables enteras 
        int opcion, numero1, numero2, suma, resta, mult,resto;

        //variables tipo double 
        double raiz, numeroRaiz, numero1div, numero2div, div, base, exponente ,potencia;
        

        System.out.println("==== CALCULADORA ====");
        System.out.println("== SELECCIONA UNA OPERACION ==");

        System.out.println(
            "\n1. SUMA\n" +
            "2. RESTA\n" + 
            "3. MULTIPLICACION\n" +
            "4. DIVISION\n" +
            "5. MODULO\n" +
            "6. RAIZ\n" +
            "7. POTENCIA");

        opcion = operacion.nextInt();
        switch (opcion) {
            case 1: //suma
                System.out.println("selecciona el primer numeros: ");
                numero1 = operacion.nextInt();
                
                System.out.println("selecciona el segundo numeros: ");
                numero2 = operacion.nextInt();
                suma = numero1 + numero2;

                System.out.println("el resultado de la suma es: "+suma);
                break;

            case 2: 
                System.out.println("Selecciiona el primer numero: ");
                numero1 = operacion.nextInt();

                System.out.println("Selecciona el segundo numero");
                numero2 = operacion.nextInt();
                resta = numero1 - numero2;
                System.out.println("El resultado de la resta" +resta);
                break;

            case 3: 
                System.out.println("Selecciiona el primer numero: ");
                numero1 = operacion.nextInt();

                System.out.println("Selecciona el segundo numero");
                numero2 = operacion.nextInt();
                mult = numero1 * numero2;
                System.out.println("El resultado de la multiplicacion:" +mult);
                break;

            case 4: 
                System.out.println("Selecciiona el primer numero: ");
                numero1div = operacion.nextFloat();

                System.out.println("Selecciona el segundo numero");
                numero2div = operacion.nextFloat();
                div = numero1div / numero2div;
                System.out.println("El resultado de la division:" +div);
                break;

            case 5: 
                System.out.println("Selecciiona el primer numero: ");
                    numero1 = operacion.nextInt();

                System.out.println("Selecciona el segundo numero: ");
                    numero2 = operacion.nextInt();
                        resto = numero1 % numero2;
                System.out.println("El resultado del resto: " +resto);
                break;

            case 6: 
                System.out.println("Selecciona un numero para sacar su raíz: ");
                    numeroRaiz = operacion.nextInt();
                    raiz = Math.sqrt(numeroRaiz);
                    System.out.println("La raiz es: "+raiz);
                break;

            case 7: 
                System.out.println("Selecciona la base a potenciar: ");
                base = operacion.nextFloat();
                System.out.println("Selecciona el exponente: ");
                exponente = operacion.nextFloat();
                potencia = Math.pow(base, exponente);
                System.out.println("El resultado de la potencia es: "+potencia);
                break;

            default:
                System.out.println("ERROR SELECCIONA UNA DE LAS OPCIONES DENTRO DEL 1- 5");
        break;
    }

        
        operacion.close();
    }
    
}
