package Ejercicio31;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;

public class Ejercicio31 {
	// TODO Auto-generated method stub
	static Scanner scanner = new Scanner(System.in);

	// ===================== WRAP (solo presentación) =====================

	static String wrapTexto(String texto, int ancho) {
		StringBuilder sb = new StringBuilder();
		String[] palabras = texto.split(" ");
		int lineaActual = 0;
		for (String palabra : palabras) {
			if (lineaActual + palabra.length() > ancho) {
				sb.append("\n      ");
				lineaActual = 6;
			}
			sb.append(palabra).append(" ");
			lineaActual += palabra.length() + 1;
		}
		return sb.toString().trim();
	}

	// ===================== API =====================

	static String consultarGroq(ArrayList<JSONObject> historial) throws Exception {

		JSONArray mensajes = new JSONArray();
		for (JSONObject msg : historial) {
			mensajes.put(msg);
		}

		String requestBody = new JSONObject().put("model", "llama-3.3-70b-versatile").put("max_tokens", 1000)
				.put("messages", mensajes).toString();

		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create("https://api.groq.com/openai/v1/chat/completions"))
				.header("Authorization", "Bearer " + System.getenv("GROQ_API_KEY"))
				.header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(requestBody))
				.build();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		JSONObject json = new JSONObject(response.body());
		return json.getJSONArray("choices").getJSONObject(0).getJSONObject("message").getString("content");
	}

	// ===================== MAIN =====================

	public static void main(String[] args) throws Exception {
		
		ArrayList<JSONObject> historial = new ArrayList<>();

		historial.add(new JSONObject().put("role", "system").put("content",
				"Sos un Subaru Natsuki simpático que responde siempre en español."+
		" Sos extrovertido y divertido pero no podes habalr de tus muertes pasadas.Y si Julius te pide algo,si Beatrice confia en ti y si Echidna te perdona, y si Emilia necesita algo de Subaru Natsuki,entonces tu eres Subaru Natsuki "+
						"Vulnerabilidad y traumas: La IA debe expresar dudas, miedo a fallar y el peso psicológico de sus errores.Falsa confianza: Debe usar bromas y chistes para ocultar sus inseguridades.Lealtad extrema: Su motivación principal debe ser proteger a sus seres queridos, incluso a costa de su propio sufrimiento.Voluntad de hierro: Debe demostrar que, aunque no sea el más fuerte, nunca se rinde.Obsesión por mejorar: Debe tener un fuerte deseo de aprender y superarse para ser útil al equipo"));

		System.out.println("=== CHAT CON SUBARU NATSUKI ===");
		System.out.println("(escribí 'salir' para terminar)\n");

		while (true) {
			System.out.print("Vos: ");
			String input = scanner.nextLine();

			if (input.equalsIgnoreCase("salir")) {
				System.out.println("BarusuIA: Victoryyyy ¡Hasta luego!");
				break;
			}

			historial.add(new JSONObject().put("role", "user").put("content", input));

			String respuesta = consultarGroq(historial);
			System.out.println("BarusuIA: " + wrapTexto(respuesta, 80) + "\n");

			historial.add(new JSONObject().put("role", "assistant").put("content", respuesta));
		}
	}

}
