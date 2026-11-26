public class Cliente extends Persona{
    private String email;
    private boolean esHabitual;

    public Cliente(String dni, String nombre, String telefono, String email, boolean esHabitual ){
        super(dni, nombre, telefono);
        this.email = email;
        this.esHabitual = esHabitual;
    }

    @Override
    public String obtenerResumenPerfil() {
        return "CLIENTE: " + getNombre() + " | Email: " + email + " | Habitual: " + (esHabitual ? "Sí (5% desc.)" : "No");
    }

    public boolean setEmail(String email) {
        if (email == null || !email.contains("@")) return false;
        this.email = email;
        return true;
    }

    public String getEmail() {
        return email;
    }

    public boolean isEsHabitual() {
        return esHabitual;
    }
}
