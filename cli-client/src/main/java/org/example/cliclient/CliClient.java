package org.example.cliclient;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Scanner;

public class CliClient {

    private static final String BFF_URL = "http://localhost:8083";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();
    private static String token = null;

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Chat System CLI ===");
        System.out.println("Logga in med: johan / 1234");
        System.out.println();

        while (true) {
            System.out.println("Vad vill du gora?");
            System.out.println("  1. Logga in");
            System.out.println("  2. Skicka meddelande");
            System.out.println("  3. Visa alla meddelanden");
            System.out.println("  4. Avsluta");
            System.out.print("> ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> login(scanner);
                case "2" -> sendMessage(scanner);
                case "3" -> getMessages();
                case "4" -> {
                    System.out.println("Hej da!");
                    return;
                }
                default -> System.out.println("Ogiltigt val, forsok igen.\n");
            }
        }
    }

    // ── Login ────────────────────────────────────────────────────
    private static void login(Scanner scanner) throws Exception {

        System.out.print("Anvandarnamn: ");
        String username = scanner.nextLine().trim();

        System.out.print("Losenord: ");
        String password = scanner.nextLine().trim();

        String body = mapper.writeValueAsString(Map.of(
                "username", username,
                "password", password
        ));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BFF_URL + "/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            Map<?, ?> result = mapper.readValue(response.body(), Map.class);
            token = (String) result.get("token");
            System.out.println("Inloggad! Token sparad.\n");
        } else {
            System.out.println("Fel anvandarnamn eller losenord.\n");
        }
    }

    // ── Send message ─────────────────────────────────────────────
    private static void sendMessage(Scanner scanner) throws Exception {

        if (token == null) {
            System.out.println("Du maste logga in forst!\n");
            return;
        }

        System.out.print("Meddelande: ");
        String content = scanner.nextLine().trim();

        System.out.print("Fran (avsandare): ");
        String sender = scanner.nextLine().trim();

        String body = mapper.writeValueAsString(Map.of(
                "sender", sender,
                "content", content
        ));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BFF_URL + "/messages"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            System.out.println("Meddelandet skickades!\n");
        } else {
            System.out.println("Nagonting gick fel: " + response.statusCode() + "\n");
        }
    }

    // ── Get messages ─────────────────────────────────────────────
    private static void getMessages() throws Exception {

        if (token == null) {
            System.out.println("Du maste logga in forst!\n");
            return;
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BFF_URL + "/messages"))
                .header("Authorization", "Bearer " + token)
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            Object[] messages = mapper.readValue(response.body(), Object[].class);
            if (messages.length == 0) {
                System.out.println("Inga meddelanden an.\n");
            } else {
                System.out.println("--- Meddelanden ---");
                for (Object msg : messages) {
                    Map<?, ?> m = (Map<?, ?>) msg;
                    System.out.println("[" + m.get("sender") + "]: " + m.get("content"));
                }
                System.out.println();
            }
        } else {
            System.out.println("Kunde inte hamta meddelanden: " + response.statusCode() + "\n");
        }
    }
}
