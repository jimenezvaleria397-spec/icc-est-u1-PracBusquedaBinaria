import java.util.Scanner;

public class App {

    // ORDENAMIENTO
    public static void ordenar(Persona[] personas) {
        for (int i = 0; i < personas.length - 1; i++) {
            for (int j = 0; j < personas.length - 1 - i; j++) {
                if (personas[j].getEdad() > personas[j + 1].getEdad()) {

                    Persona aux = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = aux;
                }
            }
        }
    }
    // BUSQUEDA BINARIA;
    public static int busquedaBinaria(Persona[] personas, int edadBuscar) {

        int bajo = 0;
        int alto = personas.length - 1;

        while (bajo <= alto) {
            int centro = (bajo + alto) / 2;
            // MOSTRAR ARREGLITO
            for (int i = bajo; i <= alto; i++) {
                System.out.print(personas[i].getEdad());
                if (i < alto) System.out.print(" | ");
            }
            System.out.println();

            // MUESTRO DATOS
            System.out.print("bajo=" + bajo + " ");
            System.out.print("alto=" + alto + " ");
            System.out.print("centro=" + centro + " ");
            System.out.print("valorCentro=" + personas[centro].getEdad() + " ");

            // Comparaciones
            if (personas[centro].getEdad() == edadBuscar) {
                System.out.println("--> ENCONTRADO");
                return centro;
            }
            if (edadBuscar > personas[centro].getEdad()) {
                System.out.println("--> DERECHA");
                bajo = centro + 1;
            } else {
                System.out.println("--> IZQUIERDA");
                alto = centro - 1;
            }
            System.out.println();
        }
        return -1;
    }
    //EJECUENCION POR FIN 
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese cantidad de Personas del listado: ");
        int n = sc.nextInt();
        sc.nextLine();
        Persona[] personas = new Persona[n];
        // INGRESO
        for (int i = 0; i < personas.length; i++) {
            System.out.println("Ingrese Persona:");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            int edad;
            //MI MENU:
            do {
                System.out.print("Edad: ");
                edad = sc.nextInt();
                if (edad < 0) {
                    System.out.println("La edad no puede ser negativa");
                }
            } while (edad < 0);
            sc.nextLine();
            personas[i] = new Persona(nombre, edad);
        }
        // ORDENAR POR COMPLETO
        ordenar(personas);

        for (int i = 0; i < personas.length; i++) {
            System.out.print(personas[i].getEdad());
            if (i < personas.length - 1) System.out.print(" | ");
        }
        System.out.println();
        // BUSCAR POR EDAD;
        System.out.print("\nValor la persona de la edad: ");
        int edadBuscar = sc.nextInt();

        int pos = busquedaBinaria(personas, edadBuscar);

        // RESULTADO FINAL ;)
        if (pos != -1) {
            System.out.println("\nLa persona con la edad " + edadBuscar +
                    " es " + personas[pos].getNombre());
        } else {
            System.out.println("\nNo se encontró persona con esa edad");
        }

        sc.close();
    }
}