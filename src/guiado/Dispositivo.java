package guiado;

public class Dispositivo {
    private static int contador = 0;
    private String nombre;
    private String tipo;
    private boolean activo;

    public Dispositivo(String nombre, String tipo) {
        setNombre(nombre);
        this.tipo = tipo;
        this.activo = false;
        contador++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void alternarEnergia() {
        activo = !activo;
    }

    public static int getTotalCreados() {
        return contador;
    }
}
