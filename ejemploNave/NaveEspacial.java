package ejemploNave;

public class NaveEspacial {
    public String nombre;
    double combustible;
    boolean enMision;

    public NaveEspacial (String nombre , double combustible, boolean enMision){
        this.nombre = nombre;
        System.out.println("La nave se llama:" + nombre);
        this.combustible = combustible;
        System.out.println("Cantidad de combustible:" + combustible);
    }

    public boolean despegar() {
        if (combustible >= 100) {
            enMision = true;
        }
        return false;
    }

    public boolean aterrizar() {
        if (combustible <= 100){
            enMision = false;
        }
        return true;
    }

    public static void consumirCombustible (double litros){
        consumirCombustible();
    }

    public void setCombustible (double combustible){
        if (combustible <= 0 && combustible >= 999.99){
            this.combustible = combustible;
        }
    }

    @Override
    public String toString() {
        return "NaveEspacial{Nombre:" + nombre + ", combustible:'" + combustible + ", enMision:'" + enMision + "'}";
    }
}
