/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajo.practico.i;
 import java.util.Scanner;
/**
 *
 * @author Emilce
 */
public class TrabajoPracticoI {

    public static void main(String[] args) {
        // El método principal llama a cada ejercicio en orden
        
        System.out.println("====================================================");
        System.out.println("             SOLUCION CASO PRÁCTICO JAVA");
        System.out.println("====================================================");

        ejercicio2_HolaMundo();
        
        System.out.println("\n----------------------------------------------------");
        ejercicio3_DeclaracionVariables();
        
        System.out.println("\n----------------------------------------------------");
        ejercicio4_LecturaDatos();
        
        System.out.println("\n----------------------------------------------------");
        ejercicio5_OperacionesAritmeticas();
        
        System.out.println("\n----------------------------------------------------");
        ejercicio6_CaracteresEscape();
        
        System.out.println("\n----------------------------------------------------");
        ejercicio8a_DivisionEntera();

        System.out.println("\n----------------------------------------------------");
        ejercicio8b_DivisionDoble();
        
        System.out.println("\n----------------------------------------------------");
        ejercicio9_CorreccionCodigo();
        
        System.out.println("\n====================================================");
        ejercicio10_PruebaEscritorio();
        System.out.println("====================================================");
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 2: Hola Mundo
    // -------------------------------------------------------------------------
    public static void ejercicio2_HolaMundo() {
        System.out.println("EJERCICIO 2: ¡Hola, Java!");
        System.out.println("¡Hola, Java!");
    }

    // -------------------------------------------------------------------------
    // EJERCICIO 3: Declaración de Variables
    // -------------------------------------------------------------------------
    public static void ejercicio3_DeclaracionVariables() {
        System.out.println("EJERCICIO 3: Declaración de Variables");
        
        String nombre = "Ana Gómez";
        int edad = 25;
        double altura = 1.68;
        boolean estudiante = true;
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Altura: " + altura + " metros");
        System.out.println("Estudiante: " + estudiante);
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 4: Lectura de Datos (Requiere Scanner)
    // -------------------------------------------------------------------------
    public static void ejercicio4_LecturaDatos() {
        System.out.println("EJERCICIO 4: Lectura de Datos (Ingrese datos abajo)");
        Scanner leer = new Scanner(System.in); 

        System.out.print("   Ingresa tu nombre: ");
        String nombre = leer.nextLine(); 
        
        System.out.print("   Ingresa tu edad: ");
        int edad = leer.nextInt();
        // Consumir el salto de línea pendiente después de nextInt()
        leer.nextLine(); 

        System.out.println("   ¡Hola, " + nombre + "! Tienes " + edad + " años.");
        // Nota: El 'scanner' se cierra al final del main para evitar cerrar System.in prematuramente
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 5: Operaciones Aritméticas (Requiere Scanner)
    // -------------------------------------------------------------------------
    public static void ejercicio5_OperacionesAritmeticas() {
        System.out.println("EJERCICIO 5: Operaciones Aritméticas (Ingrese datos abajo)");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("   Ingresa el primer número entero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("   Ingresa el segundo número entero: ");
        int num2 = scanner.nextInt();
        
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        double division = (double) num1 / num2; // Cast para división real
        
        System.out.println("   a. Suma: " + suma);
        System.out.println("   b. Resta: " + resta);
        System.out.println("   c. Multiplicación: " + multiplicacion);
        System.out.println("   d. División: " + division);
        
        // Consumir el salto de línea pendiente
        scanner.nextLine();
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 6: Caracteres de Escape
    // -------------------------------------------------------------------------
    public static void ejercicio6_CaracteresEscape() {
        System.out.println("EJERCICIO 6: Caracteres de Escape (\\n y \\\")");
        
        // \n: Salto de línea; \": Comillas dobles
        System.out.println("Nombre: Emilce Spital\nEdad: 27 años\nDirección: \"25 de mayo 1274\"");
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 8a: División Entera
    // -------------------------------------------------------------------------
    public static void ejercicio8a_DivisionEntera() {
        System.out.println("EJERCICIO 8a: División Entera (Truncamiento)");
        int a = 10;
        int b = 3;
        int resultadoInt = a / b; 
        
        System.out.println("   10 / 3 (int): " + resultadoInt + " (Se trunca el decimal)");
    }

    // -------------------------------------------------------------------------
    // EJERCICIO 8b: División Doble (Uso de Cast)
    // -------------------------------------------------------------------------
    public static void ejercicio8b_DivisionDoble() {
        System.out.println("EJERCICIO 8b: División con Double (Resultado Real)");
        int a = 10;
        int b = 3;
        // Se usa (double) para forzar la división a ser de punto flotante
        double resultadoDouble = (double) a / b; 
        
        System.out.println("   10 / 3 (double): " + resultadoDouble + " (Resultado exacto)");
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 9: Código Corregido
    // -------------------------------------------------------------------------
    public static void ejercicio9_CorreccionCodigo() {
        System.out.println("EJERCICIO 9: Código Corregido");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("   Ingresa tu nombre (Prueba de corrección): ");
        // ERROR original: Se usaba scanner.nextInt() para un String
        // CORRECCION: Usar scanner.nextLine()
        String nombre = scanner.nextLine(); 
        
        System.out.println("   Hola, " + nombre);
        // Nota: El 'scanner' se cierra al final del main
    }
    
    // -------------------------------------------------------------------------
    // EJERCICIO 10: Prueba de Escritorio (Explicación)
    // -------------------------------------------------------------------------
    public static void ejercicio10_PruebaEscritorio() {
        System.out.println("EJERCICIO 10: Prueba de Escritorio (Código)");
        
        int a = 5;
        int b = 2;
        int resultado = a / b; // 5 / 2 = 2 (por ser división de enteros)
        
        System.out.println("   int a = 5;");
        System.out.println("   int b = 2;");
        System.out.println("   int resultado = a / b;");
        System.out.println("   Resultado final (impreso por el código): " + resultado);
        System.out.println("   Explicación: El resultado es 2 porque la división entre dos 'int' (enteros) trunca el valor decimal (2.5 -> 2).");
    }
}
    

