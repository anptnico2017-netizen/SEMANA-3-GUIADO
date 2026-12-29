package guiado;

public class Main {
    public static void main(String[] args) {
        System.out.println(Dispositivo.getTotalCreados());

        Dispositivo d1 = new Dispositivo("API Gateway", "Servidor");
        Dispositivo d2 = new Dispositivo("Switch Core", "Red");
        Dispositivo d3 = new Dispositivo("Nodo Backup", "Almacenamiento");

        d1.alternarEnergia();
        d3.setNombre("   ");

        System.out.println(Dispositivo.getTotalCreados());
        System.out.println(d1.getNombre() + " | " + d1.getTipo() + " | " + d1.isActivo());
        System.out.println(d2.getNombre() + " | " + d2.getTipo() + " | " + d2.isActivo());
        System.out.println(d3.getNombre() + " | " + d3.getTipo() + " | " + d3.isActivo());
    }
}