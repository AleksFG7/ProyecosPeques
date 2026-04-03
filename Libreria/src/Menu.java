import javax.swing.*;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Libreria libreria = new Libreria();
        Scanner teclado = new Scanner(System.in);
        boolean salir = false;

            System.out.println("====================");
            System.out.println("SISTEMA DE LIBRERIA");
            System.out.println("====================");
        while(!salir){
            System.out.print("""
                    Ingresa una opcion
                    1.Agregar libro 
                    2.Mostrar Libros 
                    3.Eliminar Libro
                    4.Buscar libro(id)
                    5.Salir
                    
                    Selecciona una opcion:  
                    """);

            int opcion = Integer.parseInt(teclado.nextLine());
            switch (opcion){
                case 1 -> {
                    System.out.print("Ingresa el nombre del libro: ");
                    var nombre = teclado.nextLine();
                    System.out.print("Ingresa el precio del libro: ");
                    double precio = Double.parseDouble(teclado.nextLine());
                    System.out.print("Ingresa la cantidad de libros: ");
                    int cantidad = Integer.parseInt(teclado.nextLine());
                    libreria.agregarLibro(nombre,precio,cantidad);
                    salir = false;
                    break;
                }
                case 2->{
                    libreria.mostrarLibros();
                    break;
                }
                case 5->{
                    System.out.println("====================");
                    System.out.println("Saliendo del sistema");
                    System.out.println("====================");
                    salir = true;
                }
            }
        }
    }
}
