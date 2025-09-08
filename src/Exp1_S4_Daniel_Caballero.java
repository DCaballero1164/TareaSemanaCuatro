import java.util.Scanner;

public class Exp1_S4_Daniel_Caballero {
    
    //Se definen los asientos vacíos como variables booleanas (12 asientos amodo de simplicidad)
    static boolean A1 =false, A2 =false, A3 =false, A4 =false, A5 =false;
    static boolean B1 =false, B2 =false, B3 =false, B4 =false, B5 =false;
    static boolean C1 =false, C2 =false, C3 =false, C4 =false, C5 =false;
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //se define el elemento scanner:
        Scanner sc = new Scanner(System.in);
                
        boolean continuar = true;           //Variable que decide si el programa continua.

        String[] MenuPrincipal = {"\n--- MENÚ PRINCIPAL ---\n","(1) Comprar entrada","(0) Salir","\nSeleccione una opción:"}; //arreglo que cada valor define las partes del menu principal
        
        while (continuar) {  
            
            //Se muestra el menu principal con un ciclo for recorriendo el arreglo MenuPrincipal
            for (String menuSeleccionado : MenuPrincipal) {
                System.out.println(menuSeleccionado);
            }
            
            String opcion = sc.nextLine();  //Se captura la opcion seleecionada en la variable

            if (opcion.equals("1")) {   //opcion: comprar entrada
                
                // Mostrar plano del teatro
                System.out.println("\nPlano del Teatro:\n");
                System.out.println("     1   2   3   4   5");
                System.out.println("A | "                        
                        + (A1 ? "[X]" : "[ ]")+ " "  
                        + (A2 ? "[X]" : "[ ]")+ " " 
                        + (A3 ? "[X]" : "[ ]")+ " " 
                        + (A4 ? "[X]" : "[ ]")+ " " 
                        + (A5 ? "[X]" : "[ ]")+ " " 
                        + "   ($20.000)\n");
                System.out.println("B | "                        
                        + (B1 ? "[X]" : "[ ]")+ " "  
                        + (B2 ? "[X]" : "[ ]")+ " " 
                        + (B3 ? "[X]" : "[ ]")+ " " 
                        + (B4 ? "[X]" : "[ ]")+ " " 
                        + (B5 ? "[X]" : "[ ]")+ " " 
                        + "   ($15.000)\n"); 
                System.out.println("C | "                        
                        + (C1 ? "[X]" : "[ ]")+ " "  
                        + (C2 ? "[X]" : "[ ]")+ " " 
                        + (C3 ? "[X]" : "[ ]")+ " " 
                        + (C4 ? "[X]" : "[ ]")+ " " 
                        + (C5 ? "[X]" : "[ ]")+ " " 
                        + "   ($10.000)\n");
                
                System.out.println("Ingrese asiento (ej: A1, b5 , c2)");
                String codigo = sc.nextLine().trim().toUpperCase();
                
                if(codigo.length() < 2) {
                        System.out.println("Código Inválido");
                        continue;
                    }
                
                //extrae los datos de la entrada (asiento: fila y numero)
                char fila = codigo.charAt(0);               //caracter indice 0 (Letra)
                String numTxt = codigo.substring(1);    //caracter desde el indice 1 en adelante (numero)
                int nro;

                try {
                    nro = Integer.parseInt(numTxt); //1 BB AA

                }catch(NumberFormatException e){
                    System.out.println("Número del Asiento es inválido");
                    continue;                    
                }//cierre try-catch
                
                //Restriccion para los rangos de filas y columnas
                if(fila < 'A' || fila > 'C' || nro < 1 || nro > 5 ){
                        System.out.println("Asientos Fuera de rango (fila A-C, Columnas 1-5)");
                        continue;
                    }

                boolean ocupado = false; //agrega una variable booleana vacia
                    
                //comprueba que el asiento no esté ocupado
                if(fila == 'A'){
                    if (nro == 1) ocupado = A1;
                    else if(nro == 2) ocupado = A2;
                    else if(nro == 3) ocupado = A3;
                    else if(nro == 4) ocupado = A4;
                    else ocupado = A5;
                }

                if(fila == 'B'){
                    if (nro == 1) ocupado = B1;
                    else if(nro == 2) ocupado = B2;
                    else if(nro == 3) ocupado = B3;
                    else if(nro == 4) ocupado = B4;
                    else  ocupado = B5;
                }


                if(fila == 'C'){
                    if (nro == 1) ocupado = C1;
                    else if(nro == 2) ocupado = C2;
                    else if(nro == 3) ocupado = C3;
                    else if(nro == 4) ocupado = C4;
                    else ocupado = C5;
                }

                //valida que ocupado sea FALSE sinio envia un mensaje que está ocupado
                if(ocupado){
                    System.out.println("[X] Ese Asiento ya está Ocupado, Elegir Otro.");
                    continue;
                }
                
                // Solicita la edad 
                System.out.print("Ingrese su edad: ");
                int edad;
                try {
                    edad = Integer.parseInt(sc.nextLine());
                    if (edad <= 0 || edad > 120) {              //valida la edad considerando un maximo de 120 años
                        System.out.println("Edad no válida.");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Debe ingresar un número.");
                    continue;
                }//cierre try-catch

                // Determina el descuento estudiante o 3ra edad (considerando estudiante <=25 años, 3ra edad >=60 años)
                double descuento = 0;
                
                if (edad >= 60) {
                    descuento = 0.15;
                } else if (edad <= 25) {
                    descuento = 0.10;
                }

                //establece un precio para la fila seleccionada
                double precio = 0;                                  //se define como flotante el precio de la entrada sin descuento
                if (fila == 'A') precio = 20000.0;
                else if (fila == 'B') precio = 15000.0;
                else precio = 10000.0;
                
                //Se calcula el precio final con un ciclo do-while
                double precioFinal = 0;
                boolean salirCompra = false;
                do {
                    precioFinal = precio - (precio * descuento);    //calcula el precio total con descuento
                    
                    //se muetra el resumen de compra (precios sin decimales)
                    System.out.println("\nUbicación (fila): " + fila);
                    System.out.printf("Precio base: $%.0f\n", precio);
                    System.out.printf("Descuento aplicado: %.0f%%\n", descuento * 100);
                    System.out.printf("Precio final a pagar: $%.0f\n", precioFinal);

                    System.out.print("\n¿Desea confirmar la compra? (s/n): ");
                    String confirmar = sc.nextLine().trim().toLowerCase();

                    if (confirmar.equals("s")) {    //confirma la compra
                        salirCompra = true;

                        // Marcar el asiento como ocupado
                        if(fila == 'A'){
                            if (nro == 1) A1 = true;
                            else if(nro == 2) A2 = true;
                            else if(nro == 3) A3 = true;
                            else if(nro == 4) A4 = true;
                            else A5 = true;
                        } else if(fila == 'B'){
                            if (nro == 1) B1 = true;
                            else if(nro == 2) B2 = true;
                            else if(nro == 3) B3 = true;
                            else if(nro == 4) B4 = true;
                            else B5 = true;
                        } else {
                            if (nro == 1) C1 = true;
                            else if(nro == 2) C2 = true;
                            else if(nro == 3) C3 = true;
                            else if(nro == 4) C4 = true;
                            else C5 = true;
                        }
                        
                        System.out.println("¡Gracias por su compra, disfrute la función!");
                        
                    } else if (confirmar.equals("n")) { //cancela la compra
                        salirCompra=true;
                        System.out.println("Compra cancelada.");
                    
                    } else {
                        System.out.println("Error: debe ingresar una opción válida.\n");
                    }
                } while (!salirCompra);

            } else if (opcion.equals("0")) {    //opcion: Salir
                continuar = false; //"continuar" cambia a false y sale del programa
                System.out.println("Gracias por usar el sistema del Teatro Moro."); //Mensaje de despedida
                
            } else {
                System.out.println("Opción inválida. Intente nuevamente."); //mensaje de error al ingresar la opcion distinta a 1 o 2.
            }
        }

        sc.close();
    }
}