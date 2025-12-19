public class Persona {
    protected String nombre;
    protected int edad;
    protected double altura; // metros
    protected double peso; // kg
    protected double envergadura; // metros


    public Persona(String nombre, int edad, double altura, double peso, double envergadura) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.peso = peso;
        this.envergadura = envergadura;
    }
}