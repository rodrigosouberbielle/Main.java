
public class Jugador extends Persona {
    private String posicion;
    private String mejorHabilidad;

    public Jugador(String nombre, int edad, double altura, double peso, double envergadura,
                          String posicion, String mejorHabilidad) {
        super(nombre, edad, altura, peso, envergadura);
        this.posicion = posicion;
        this.mejorHabilidad = mejorHabilidad;
    }

    public String getPosicion() {
        return posicion;
    }

    public double[] getDatosFisicos() {
        return new double[]{altura, peso, envergadura};
    }
}
