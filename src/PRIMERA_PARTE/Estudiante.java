package PRIMERA_PARTE;

public class Estudiante {

    private String nombre;
    private String codigo;
    private String carrera;


    public Estudiante(String nombre, String codigo, String carrera) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.carrera = carrera;
    }


    public void estudiar() {
        System.out.println(nombre + " está estudiando la carrera de " + carrera + ".");
    }

    public void presentarExamen() {
        System.out.println(nombre + " está presentando un examen.");
    }
}

