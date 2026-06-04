import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Diccionario {

    public static void main(String[] args) {

        // Crear diccionario Español - Inglés
        Map<String, String> diccionario = new HashMap<>();

        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("escuela", "school");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("ventana", "window");
        diccionario.put("puerta", "door");
        diccionario.put("coche", "car");
        diccionario.put("ciudad", "city");
        diccionario.put("amigo", "friend");
        diccionario.put("familia", "family");
        diccionario.put("comida", "food");
        diccionario.put("agua", "water");
        diccionario.put("sol", "sun");
        diccionario.put("bailar", "dance");
        diccionario.put("árbol", "tree");
        diccionario.put("flor", "flower");
        diccionario.put("trabajo", "work");

        Scanner scanner = new Scanner(System.in);

        int respuestasCorrectas = 0;
        int respuestasIncorrectas = 0;

        // Obtener lista de palabras y mezclarlas
        List<String> palabrasEspanol = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabrasEspanol);

        System.out.println("=== EXAMEN DE TRADUCCIÓN ESPAÑOL - INGLÉS ===\n");

        // Seleccionar 5 palabras aleatorias
        for (int i = 0; i < 5; i++) {

            String palabraEspanol = palabrasEspanol.get(i);
            String traduccionCorrecta = diccionario.get(palabraEspanol);

            System.out.print("Traduce la palabra \"" + palabraEspanol + "\": ");
            String respuestaUsuario = scanner.nextLine().trim();

            if (respuestaUsuario.equalsIgnoreCase(traduccionCorrecta)) {
                System.out.println("✓ Correcto\n");
                respuestasCorrectas++;
            } else {
                System.out.println("✗ Incorrecto. La respuesta correcta es: "
                        + traduccionCorrecta + "\n");
                respuestasIncorrectas++;
            }
        }

        System.out.println("===== RESULTADOS =====");
        System.out.println("Respuestas correctas: " + respuestasCorrectas);
        System.out.println("Respuestas incorrectas: " + respuestasIncorrectas);

        scanner.close();
    }
}