package Actividad8marce;

public class guerrero extends Personaje {
    private String arma;
    public guerrero(String nombre, int nivel_personaje, int vida, int daño, String arma) {
        super(nombre, nivel_personaje, vida, daño);
        this.arma = arma;
    }
    public void atacar(Personaje enemigo) {
        enemigo.recibirDaño(getAtaque());
    }
    public void mostrarInfo() {
        System.out.println(mostrarDatos());
        System.out.println("Arma: " + arma);
    }
}