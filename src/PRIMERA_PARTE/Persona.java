package PRIMERA_PARTE;

public class Persona {

        private String nombre;
        private int edad;
        private String genero;


        public Persona(String nombre, int edad, String genero) {
            this.nombre = nombre;
            this.edad = edad;
            this.genero = genero;
        }


        public void mostrarInfo() {
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
            System.out.println("Género: " + genero);
        }
}
