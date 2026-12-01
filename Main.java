package Actividad8marce;

public class Main {

    public static void main(String[] args) {

        guerrero mara = new guerrero("Aldo", 5, 100, 20, "Espada de fuego");
        guerrero dona = new guerrero("Nara", 4, 90, 15, "Hacha de guerra");

        System.out.println("=== PERSONAJE 1 ===");
        mara.mostrarInfo();

        System.out.println();

        System.out.println("=== PERSONAJE 2 ===");
        dona.mostrarInfo();

        System.out.println();

        System.out.println(">> Aldo ataca a Nara.");
        mara.atacar(dona);

        System.out.println();

        System.out.println("=== PERSONAJE 2 DESPUÉS DEL ATAQUE ===");
        dona.mostrarInfo();
        System.out.println("¿Nara sigue viva? " + dona.estavivo());

        System.out.println();

        System.out.println(">> Aldo entrena y sube de nivel.");
        mara.subirnivel();

        System.out.println();

        System.out.println("=== PERSONAJE 1 ACTUALIZADO ===");
        mara.mostrarInfo();
    }
}