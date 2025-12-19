import java.util.Scanner;
import java.io.IOException;

public class GuiaEntrenamiento {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Scanner sc = new Scanner(System.in);

        // ===== REGISTRO DEL JUGADOR =====
        System.out.println("=== Registro del jugador ===");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        System.out.print("Altura (m): ");
        double altura = sc.nextDouble();

        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Envergadura (m): ");
        double envergadura = sc.nextDouble();
        sc.nextLine();

        System.out.print("Posicion (Base, SG, Alero, Ala-Pivot, Centro): ");
        String posicion = sc.nextLine();

        System.out.print("Mejor habilidad: ");
        String habilidad = sc.nextLine();

        Jugador usuario = new Jugador(
                nombre, edad, altura, peso, envergadura, posicion, habilidad
        );

        // ===== JUGADORES NBA =====
        JugadorNBA[] nba = {
                new JugadorNBA("Stephen Curry", "Base", 1.88, 84, 1.91),
                new JugadorNBA("Michael Jordan", "SG", 1.98, 98, 2.16),
                new JugadorNBA("LeBron James", "Alero", 2.06, 113, 2.14),
                new JugadorNBA("Giannis", "Ala-Pivot", 2.11, 110, 2.21),
                new JugadorNBA("Shaquille O'Neal", "Centro", 2.16, 147, 2.31)
        };

        JugadorNBA parecido = null;
        double menor = Double.MAX_VALUE;

        for (JugadorNBA j : nba) {
            if (j.posicion.equalsIgnoreCase(usuario.getPosicion())) {
                double diff = j.similitud(usuario.getDatosFisicos());
                if (diff < menor) {
                    menor = diff;
                    parecido = j;
                }
            }
        }

        // ===== RESULTADO =====
        System.out.println("\n=== RESULTADO ===");
        if (parecido != null) {
            System.out.println("Te pareces más a: " + parecido.nombre);
            parecido.mostrarRutinaCancha();
            parecido.mostrarRutinaGimnasio();
        }

        // ===== ARCHIVOS DE TEXTO (DEL PROFE) =====
        System.out.println("\n=== RUTINA DESDE ARCHIVO TXT ===");
        ManejoArchivosTexto archivosTexto = new ManejoArchivosTexto();
        archivosTexto.leerArchivo("ejemplo1.txt");

        // ===== ARCHIVOS BINARIOS (DEL PROFE) =====
        ObjetoX obj = new ObjetoX(
                1,
                Math.random(),
                nombre + " - " + posicion
        );

        ManejoArchivosBinarios.writeObjectToFile(obj, "jugador.bin");

        System.out.println("\nJugador guardado en archivo binario.");

        ObjetoX objLeido = (ObjetoX)
                ManejoArchivosBinarios.readObjectFromFile("jugador.bin");

        System.out.println("\n=== DATOS LEIDOS DESDE BINARIO ===");
        objLeido.mostrarContenido();

        sc.close();
    }
}

