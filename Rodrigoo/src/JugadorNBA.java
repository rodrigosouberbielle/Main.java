
public class JugadorNBA implements Rutina {
    String nombre;
    String posicion;
    double altura, peso, envergadura;

    public JugadorNBA(String nombre, String posicion, double altura, double peso, double envergadura) {
        this.nombre = nombre;
        this.posicion = posicion;
        this.altura = altura;
        this.peso = peso;
        this.envergadura = envergadura;
    }

    public double similitud(double[] datosUsuario) {
        return Math.abs(altura - datosUsuario[0])
                + Math.abs(peso - datosUsuario[1])
                + Math.abs(envergadura - datosUsuario[2]);
    }

    @Override
    public void mostrarRutinaCancha() {
        System.out.println("Rutina en cancha estilo " + nombre + ":");
        System.out.println("- Dribbling 20 min");
        System.out.println("- Tiros desde tu posicion 30 min");
        System.out.println("- 1 vs 1 y juego real 20 min");
    }

    @Override
    public void mostrarRutinaGimnasio() {
        System.out.println("Rutina de gimnasio estilo " + nombre + ":");
        System.out.println("- Fuerza general (pierna y core)");
        System.out.println("- Explosividad y salto");
        System.out.println("- Trabajo funcional 3 dias por semana");
    }
}
