public class Libro {
    private int idLibro;
    private String nombreLibro;
    private Double precioLibro;
    private int inventarioLibro;
    private static int contadorLibros;


    //Constructor con argumentos
    public Libro(String nombre,Double precio,int cantidad){
        this.idLibro = ++contadorLibros;
        this.nombreLibro = nombre;
        this.precioLibro = precio;
        this.inventarioLibro = cantidad;
    }
    //Getters y setters
    public int getIdLibro() {
        return idLibro;
    }

    public Double getPrecioLibro() {
        return precioLibro;
    }

    public void setPrecioLibro(Double precioLibro) {
        this.precioLibro = precioLibro;
    }

    public String getNombreLibro() {
        return nombreLibro;
    }

    public void setNombreLibro(String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }

    public static int getContadorLibros() {
        return contadorLibros;
    }
    public int getInventarioLibro() {
        return inventarioLibro;
    }

    public void setInventarioLibro(int inventarioLibro) {
        this.inventarioLibro = inventarioLibro;
    }
    //Clase para mostrar el libro
    @Override
    public String toString() {
        return "Libro{" +
                "idLibro=" + idLibro +
                ", nombreLibro='" + nombreLibro + '\'' +
                ", precioLibro=" + precioLibro +
                ", inventarioLibro=" + inventarioLibro +
                '}';
    }
}
