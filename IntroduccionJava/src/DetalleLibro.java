public class DetalleLibro {
    public static void main(String[] args) {
        //Detalle de un Libro

        //Se almacena en el Heap
        String tituloLibro = "El señor de los anillo";

        //Estas variables que son primitivas, se van a almacenar en stack
        int anioPublicacion = 1954;
        boolean libroDisponible = true;
        double precio = 500.50;

        System.out.println(tituloLibro);
        System.out.println(anioPublicacion);
        System.out.println(libroDisponible);
        System.out.println(precio);

        //Que sucede si queremos modificar el titulo del libro?
        //Se crea un nuevo objeto en el heap , se crea un nuevo objeto y apuntamos a la nueva referencia
        //El recolector de basura va y busca esas variables que apuntan a ese objeto , lo elimina
        tituloLibro = "El Señor de los Anillos";

        System.out.println(tituloLibro);
    }
}
