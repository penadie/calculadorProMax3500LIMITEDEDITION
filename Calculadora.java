import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // definir variables
        // raiz cuadrada solo pregunta por un numero

        double numero1, numero2, resultado;
        int opcion;
        boolean condicion = true;


        // inicia de do-while


        /** 
        Debe validar casos importantes
        Como mínimo:

        - no dividir por cero
        - no sacar raíz cuadrada de números negativos
        - no hacer módulo con divisor cero
        - mostrar mensaje cuando la opción sea inválida
        */

        do{
            // switches
            System.out.println("-----------Calculador PRO MAX 3500 version limitada ---------");
            System.out.println("Menu:");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir ");
            System.out.println("5. Potencio");
            System.out.println("6. Raiz Cuadrada");
            System.out.println("7. Modulo de una división");

            System.out.println("PARA SALIR PRESIONE 0");

            System.out.print("Que desea, ingrese un número: ");
            
            // switches
            opcion = scanner.nextInt();

            // A la variable resultado le otorgamos el valor devuelto en cada
            // caso
            resultado = switch (opcion) {
                
                // caso 1 Hacer una suma con dos valores preguntados al usuario
                case 1 -> {
                    // le preguntamos al usuario por los datos
                    System.out.print("Ingrese primer número: ");
                    numero1 = scanner.nextInt();
                    
                    System.out.print("Ingrese segundo número: ");
                    numero2 = scanner.nextInt();
                    // asignamos a la variable el resultado del metodo suma, usando yield. 
                    yield sumar(numero1, numero2);
                }

                case 2 -> {
                    // le preguntamos al usuario por los datos
                    System.out.print("Ingrese primer número: ");
                    numero1 = scanner.nextInt();
                    
                    System.out.print("Ingrese segundo número: ");
                    numero2 = scanner.nextInt();
                    // asignamos a la variable el resultado del metodo suma, usando yield. 
                    yield restar(numero1, numero2);
                }
                case 3 -> {
                    // le preguntamos al usuario por los datos
                    System.out.print("Ingrese primer número: ");
                    numero1 = scanner.nextInt();
                    
                    System.out.print("Ingrese segundo número: ");
                    numero2 = scanner.nextInt();
                    // asignamos a la variable el resultado del metodo suma, usando yield. 
                    yield multiplicar(numero1, numero2);
                }
                case 4 -> {
                    // le preguntamos al usuario por los datos
                    System.out.print("Ingrese primer número: ");
                    numero1 = scanner.nextInt();
                    
                    System.out.print("Ingrese segundo número: ");
                    numero2 = scanner.nextInt();

                    // validacion de no dividir por cero
                    if (numero2 == 0){
                        System.out.println("No se puede dividir por cero. Vuelve a intentarlo");
                    }
                    // asignamos a la variable el resultado del metodo suma, usando yield. 
                    yield dividir(numero1, numero2);
                }
                case 5 -> {
                    System.out.print("Ingrese base número: ");
                    numero1 = scanner.nextInt();
                    
                    System.out.print("Ingrese exponente número: ");
                    numero2 = scanner.nextInt();

                    yield potencia(numero1 , numero2);
                }
                case 6 -> {
                    System.out.println("Sacar la raiz cuadrada de: ");
                    numero1  = scanner.nextDouble();
                    if (numero1 <= 0) {
                        System.out.println("Hermanito no se puede");
                    } else {
                        System.out.println("Exito");
                    }
                    yield raizCuadrada(numero1);
                }
                case 7 -> {
                    // le preguntamos al usuario por los datos
                    System.out.print("Ingrese primer número: ");
                    numero1 = scanner.nextInt();
                    
                    System.out.print("Ingrese segundo número: ");
                    numero2 = scanner.nextInt();

                    // validacion de no dividir por cero
                    if (numero2 == 0){
                        System.out.println("No se puede dividir por cero. Vuelve a intentarlo");
                    } else {
                        System.out.println("Exito");
                    }
                    // asignamos a la variable el resultado del metodo suma, usando yield. 
                    yield modulo(numero1, numero2);
                }
                // asignar condicion de loop a falsa para poder salir.
                default -> {
                    condicion = false;
                    yield 1;
                }
            };
            
            System.out.println("Resultado: "+resultado);
            
             
        }while(condicion);

/*        
        System.out.println(sumar(1, 2));
        System.out.println(restar(1, 2));
        System.out.println(multiplicar(1, 2));
        System.out.println(dividir(15, 3));
        System.out.println(potencia(5, 3));
        System.out.println(raizCuadrada(144));
        System.out.println(modulo(1645748, 11));
*/
        scanner.close();
    }

    public static double sumar(double a, double b) {
        return a+b;
    }
    public static double restar(double a, double b) {
        return a-b;
    }
    public static double multiplicar(double a, double b) {
        return a*b;
    }
    public static double dividir(double a, double b) {
        return a/b;
    }
    public static double potencia(double base, double exponente){
        return Math.pow(base,exponente);
    }
    public static double raizCuadrada(double numero){
        return Math.sqrt(numero);
    }
    public static double modulo(double a, double b){
        return a%b;
    }




}