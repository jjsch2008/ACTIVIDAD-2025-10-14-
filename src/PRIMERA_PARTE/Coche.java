package PRIMERA_PARTE;

public class Coche {
    private String marca;
    private String modelo;
    private int año;


    public Coche(String marca, String modelo, int año) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
    }


    public void arrancar() {
        System.out.println("El coche " + marca + " está arrancando...");
    }

    public void detener() {
        System.out.println("El coche " + marca + " se ha detenido.");
    }

}
