import java.util.*;

public class DiccionarioEspEng {
    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Crear el diccionario
        HashMap<String, String> diccionario = new HashMap<>;

        diccionario.put("casa", "house");
        diccionario.put("gallina", "chicken");
        diccionario.put("gato", "cat");
        diccionario.put("agua", "water");
        diccionario.put("comida", "food");
        diccionario.put("perro", "dog");
        diccionario.put("amor", "love");
        diccionario.put("friend", "amigo");
        diccionario.put("madre", "mom");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("estrella", "star");
        diccionario.put("planeta", "planet");
        diccionario.put("amigo", "friend");
        diccionario.put("plato", "dish");
        diccionario.put("padre", "dad");
        diccionario.put("ciudad", "city");
        diccionario.put("pais", "country");
        diccionario.put("caja", "box");
        diccionario.put("escuela", "school");

        // 2. Transformarlo en lista
        List<String> palabras = new ArrayList<>(diccionario.keySet());

        int correctas = 0;
        int incorrectas = 0;

        System.out.println("Traduce las siguientes palabras al inglés:\n");

        // 3. Selecctor de  5 palabras random
        for (int i = 0; i < 5; i++) {
            int indice = random.nextInt(palabras.size());
            String palabraEsp = palabras.get(indice);
            String traduccionCorrecta = diccionario.get(palabraEsp);

            System.out.print("Palabra: " + palabraEsp + " → ");
            String respuestaUsuario = scanner.nextLine().toLowerCase().trim();
    }

        // 4. Validar respuesta
        if (respuestaUsuario.equals(traduccionCorrecta)) {
            System.out.println("Correcto ✅\n");
            correctas++;
        } else {
            System.out.println("Incorrecto ❌. Respuesta correcta: " + traduccionCorrecta + "\n");
            incorrectas++;
        }

        // Evitar que se repitan palabras
        palabras.remove(indice);
    }

    // 5. Mostrar resultados
        System.out.println("Resultados finales:");
        System.out.println("Correctas: " + correctas);
        System.out.println("Incorrectas: " + incorrectas);

        scanner.close();
}