import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.salesianos.participante.Participante;

public class App {
    public static void main(String[] args) {
        
        // c.i. Crea un HashSet de participantes
        Set<Participante> participantes = new HashSet<>();

        String[][] datos = {
            {"J001", "Adrián", "Junior"},
            {"J002", "Paula", "Junior"},
            {"J003", "Samuel", "Senior"},
            {"J001", "Adrián repetido", "Senior"}, // Este es el duplicado
            {"J004", "Claudia", "Senior"},
            {"J005", "Diego", "Junior"},
            {"J006", "Alba", "Experto"}
        };

        int intentosAñadir = datos.length;

        for (String[] dato : datos) {
            participantes.add(new Participante(dato[0], dato[1], dato[2]));
        }

        System.out.println("--- CONTENIDO DEL SET ---");
        for (Participante p : participantes) {
            System.out.println(p);
        }
        System.out.println();

        System.out.println("Participantes que se intentaron añadir: " + intentosAñadir);

        System.out.println("Participantes reales en el Set: " + participantes.size());
        System.out.println();

        // No se añaden duplicados porque el HashSet utiliza automáticamente los métodos 
        // equals() y hashCode() que hemos creado en la clase Participante. Al configurar 
        // estos métodos para que miren únicamente el "idJugador", el Set se da cuenta 
        // de que el segundo participante "J001" tiene el mismo DNI/código que el primero, 
        // así que lo detecta como repetido y lo descarta automáticamente para mantener 
        // la lista limpia y sin copias.

        Map<String, Integer> contadorCategorias = new HashMap<>();
    
        for (Participante p : participantes) {
            String categoria = p.getCategoria();
            //getOrDefault busca si la categoría ya existe en el mapa. Si no, devuelve 0. Luego, le suma 1 al valor y lo actualiza en el mapa.
            contadorCategorias.put(categoria, contadorCategorias.getOrDefault(categoria, 0) + 1);
        }

        System.out.println("--- MAPA DE CONTEO POR CATEGORÍAS ---");
        for (Map.Entry<String, Integer> entrada : contadorCategorias.entrySet()) {
            System.out.println("Categoría: " + entrada.getKey() + " -> Total: " + entrada.getValue());
        }
        System.out.println();

        System.out.println("Participantes en la categoría Junior: " + contadorCategorias.get("Junior"));

        System.out.println("¿Existe la categoría Experto en el mapa? " + contadorCategorias.containsKey("Experto"));

        if (contadorCategorias.containsKey("Experto")) {
            contadorCategorias.remove("Experto");
            System.out.println("[INFO] Categoría 'Experto' eliminada del mapa.");
        }
        System.out.println();

        System.out.println("--- TODAS LAS CLAVES (CATEGORÍAS RESTANTES) ---");
        System.out.println(contadorCategorias.keySet());
    }
}