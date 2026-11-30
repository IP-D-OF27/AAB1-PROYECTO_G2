import java.util.Scanner;
public class ProyectoSeguimientoAlimentacion {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int totalComidas = 0;
        int desayunos = 0, almuerzos = 0, cenas = 0;
        int omitidas = 0;
        int frutas = 0, cereales = 0, carnes = 0, otros = 0;
        int diasCompletos = 0;
        int dia = 1;
        char respuesta;
        while (dia <= 7) {
            System.out.println("\n--------- DIA " + dia + " ---------");
            int comidasDelDia = 0;
            int c = 1;
            while (c <= 3) {
                String nombre;
                if (c == 1) {
                    nombre = "Desayuno";
                } else if (c == 2) {
                    nombre = "Almuerzo";
                } else {
                    nombre = "Cena";
                }
                respuesta = ' ';
                while (respuesta != 'S' && respuesta != 's' && respuesta != 'N' && respuesta != 'n') {
                    System.out.print("Realizo el " + nombre + "? (S/N): ");
                    respuesta = tcl.next().charAt(0);
                    if (respuesta != 'S' && respuesta != 's' && respuesta != 'N' && respuesta != 'n') {
                        System.out.println("Respuesta incorrecta. Escriba S o N.");
                    }
                }
                if (respuesta == 'S' || respuesta == 's') {
                    totalComidas++;
                    comidasDelDia++;
                    if (c == 1) {
                        desayunos++;
                    } else if (c == 2) {
                        almuerzos++;
                    } else {
                        cenas++;
                    }
                    int tipo = 0;
                    while (tipo < 1 || tipo > 4) {
                        System.out.println("Tipo de alimento predominante:");
                        System.out.println("1. Frutas y verduras");
                        System.out.println("2. Cereales y tuberculos");
                        System.out.println("3. Carnes, huevos y legumbres");
                        System.out.println("4. Otros alimentos");
                        System.out.print("Elija una opcion (1-4): ");
                        if (tcl.hasNextInt()) {
                            tipo = tcl.nextInt();
                            if (tipo < 1 || tipo > 4) {
                                System.out.println("Opcion incorrecta. Intente nuevamente.");
                            }
                        } else {
                            tcl.next();
                            System.out.println("Debe ingresar un numero. Intente nuevamente.");
                        }
                    }
                    switch (tipo) {
                        case 1: frutas++; break;
                        case 2: cereales++; break;
                        case 3: carnes++; break;
                        case 4: otros++; break;
                    }
                } else {
                    omitidas++;
                }
                c++;
            }
            System.out.println("\n--- Resumen del dia " + dia + " ---");
            System.out.println("Comidas realizadas: " + comidasDelDia);
            System.out.println("Comidas omitidas: " + (3 - comidasDelDia));
            if (comidasDelDia == 3) {
                diasCompletos++;
            }
            dia++;
        }
        double promedio = totalComidas / 7.0;
        double porcentaje = (totalComidas * 100.0) / 21;
        System.out.println("\n===== RESULTADOS DE LA SEMANA =====");
        System.out.println("Total de comidas realizadas: " + totalComidas);
        System.out.println("Desayunos: " + desayunos);
        System.out.println("Almuerzos: " + almuerzos);
        System.out.println("Cenas: " + cenas);
        System.out.println("Comidas omitidas: " + omitidas);
        System.out.println("Frutas y verduras: " + frutas);
        System.out.println("Cereales y tuberculos: " + cereales);
        System.out.println("Carnes, huevos y legumbres: " + carnes);
        System.out.println("Otros alimentos: " + otros);
        System.out.printf("Promedio diario de comidas: %.2f%n", promedio);
        System.out.printf("Porcentaje de comidas realizadas: %.2f%%%n", porcentaje);
        System.out.println("Dias con las 3 comidas: " + diasCompletos);
    }
}