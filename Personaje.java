package Actividad8marce;

public class Personaje {

    protected String nombre;
    private int nivel_personaje;
    private int vida;
    private int daño;

    public Personaje(String nombre, int nivel, int hp, int ataque) {
        this.nombre = nombre;
        this.nivel_personaje = nivel;
        this.vida = hp;
        this.daño = ataque;
    }

    public String mostrarDatos() {
        return "Personaje [nombre=" + nombre + ", nivel=" + nivel_personaje
                + ", hp=" + vida + ", ataque=" + daño + "]";
    }

    public void subirnivel() {
        nivel_personaje++;
        vida += 10;
        daño += 5;
    }

    public void recibirDaño(int dañoRecibido) {
        vida -= dañoRecibido;

        if (vida < 0) {
            vida = 0;
        }
    }

    public boolean estavivo() {
        return vida > 0;
    }

    protected int getAtaque() {
        return daño;
    }
}