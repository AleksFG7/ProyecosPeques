import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Libreria {

    ArrayList<Libro> libros = new ArrayList<>();

    //Contructor Vacio
    public Libreria (){}

    //Metodos
    public void agregarLibro(String nombre,Double precio,int cantidad){
        boolean esEncontrado = false;

        for(Libro libro: libros){
            if(libro.getNombreLibro().equals(nombre)){
                System.out.println("Ese libro ya ha sido agregado,ingresa el stock a agregar: ");
                esEncontrado = true;
                libro.setInventarioLibro((libro.getInventarioLibro()+cantidad));
            }
        }
        if(!esEncontrado){
            Libro libro = new Libro(nombre,precio,cantidad);
            libros.add(libro);
            System.out.println("Libro agregado con exito\n");
        }
    }

    public void mostrarLibros(){
        for(Libro libro:libros){
            System.out.println(libro.toString());
        }

    }

}
