import com.google.gson.*;
import java.io.InputStreamReader;
import java.net.URL;

public class Main {

    public static void main(String[] args) {

        try {

            // URL de la API que devuelve 50 usuarios aleatorios en formato JSON
            URL url = new URL("https://randomuser.me/api/?results=50");

            // Abrimos la conexión y leemos los datos que llegan desde internet
            InputStreamReader reader = new InputStreamReader(url.openStream());

            // Convertimos el JSON recibido en un objeto manejable en Java
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

            // Dentro del JSON existe un array llamado "results"
            // que contiene todos los usuarios
            JsonArray results = json.getAsJsonArray("results");

            // Recorremos todos los usuarios uno por uno
            for (JsonElement element : results) {

                // Convertimos cada usuario en un objeto JSON
                JsonObject user = element.getAsJsonObject();

                // Obtenemos el nombre
                String nombre = user
                        .getAsJsonObject("name")
                        .get("first")
                        .getAsString();

                // Obtenemos el apellido
                String apellido = user
                        .getAsJsonObject("name")
                        .get("last")
                        .getAsString();

                // Obtenemos la ciudad como dirección
                String direccion = user
                        .getAsJsonObject("location")
                        .get("city")
                        .getAsString();

                // Obtenemos el correo electrónico
                String correo = user
                        .get("email")
                        .getAsString();

                // Obtenemos el teléfono
                String telefono = user
                        .get("phone")
                        .getAsString();

                // Mostramos toda la información por consola
                System.out.println("Nombre: " + nombre);
                System.out.println("Apellido: " + apellido);
                System.out.println("Dirección: " + direccion);
                System.out.println("Correo: " + correo);
                System.out.println("Teléfono: " + telefono);

                // Línea separadora para que quede más limpio
                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {

            // Si ocurre algún error, lo mostramos por consola
            System.out.println("Ha ocurrido un error:");
            e.printStackTrace();
        }
    }
}