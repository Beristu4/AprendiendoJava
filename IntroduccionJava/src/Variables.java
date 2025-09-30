public class Variables {

    public static void main(String[] args) {
        //Que es una variable? Una variable es un espacio en memoria que almacena un valor
        //Y que puede modificarse durante la ejecucion del programa

        //--Tipos de variables
            //--Tipo primitivos
            //Enteros: long, int,short,byte
            //Caracter: char
            //Booleanos: boolean
            //Punto Flotante: float, double

            //--Tipo Referencia
            //Objetos: int{}
            //Arreglos: int [] , string[]

        //Como se declaran las variables?
        //TIPO NOMBRE = VALOR

        String nombre = "Agustin";
        int edad = 27; //Tipo entero
        double precio = 300.40; //Tipo Punto Flotante
        boolean disponible = true; //Tipo boolean
        char genero; //Tipo Caracter

        //Despues le podemos asignar el valor
        genero = 'M';

        //Queremos acceder al valor de estas variables

        System.out.println("Precio: " + precio);
        System.out.println("Disponible: " + disponible);
        System.out.println("Genero: " + genero);
    }
}
