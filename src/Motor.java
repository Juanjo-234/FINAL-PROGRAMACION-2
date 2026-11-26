public class Motor {
    private final String numeroSerie;
    private final String tipoCombustible;
    private int caballosFuerza;

    public Motor(String numeroSerie, String tipoCombustible, int caballosFuerza){
        this.numeroSerie = numeroSerie;
        this.tipoCombustible = tipoCombustible;
        this.caballosFuerza = Math.max(caballosFuerza, 1);
    }

    public String getNumeroSerie() {return numeroSerie;}
    public String getTipoCombustible() {return tipoCombustible;}
    public int getCaballosFuerza() {return caballosFuerza;}

    @Override
    public String toString() {
        return tipoCombustible + "(" + caballosFuerza + " HP, SERIE: " + numeroSerie + ")";
    }
}
