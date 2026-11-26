public abstract class Persona {
    private String dni;
    private String nombre;
    private String telefono;

    public Persona(String dni, String nombre, String telefono){
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public abstract String obtenerResumenPerfil();

    public boolean setTelefono(String telefono){
        if (telefono == null || telefono.trim().isEmpty()) return false;
        this.telefono = telefono;
        return true;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String toString() {
        return nombre + " (DNI: " + dni + ", Tel: " + telefono + ")";
    }
}
