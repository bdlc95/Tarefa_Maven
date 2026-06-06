package br.com.brunodelima;

import com.google.gson.Gson;
import org.apache.commons.lang3.StringUtils;

public class App {

    public static void main(String[] args) {

        // --- GSON: converte objeto Java em JSON ---
        System.out.println("=== GSON ===");
        Produto produto = new Produto("Teclado Mecânico", 350.00, "Redragon");
        Gson gson = new Gson();
        String json = gson.toJson(produto);
        System.out.println("Objeto -> JSON: " + json);

        Produto produtoDoJson = gson.fromJson(json, Produto.class);
        System.out.println("JSON -> Objeto: " + produtoDoJson);

        // --- APACHE COMMONS LANG ---
        System.out.println("\n=== APACHE COMMONS LANG ===");
        String texto = "  bruce lima  ";
        System.out.println("Original:     '" + texto + "'");
        System.out.println("Capitalizado: '" + StringUtils.capitalize(texto.trim()) + "'");
        System.out.println("Maiúsculo:    '" + StringUtils.upperCase(texto.trim()) + "'");
        System.out.println("É vazio?       " + StringUtils.isBlank(texto));
        System.out.println("É vazio?       " + StringUtils.isBlank("   "));

        // --- LOMBOK ---
        System.out.println("\n=== LOMBOK ===");
        Cliente cliente = new Cliente("Bruce Lima", "123.456.789-00", "bruce@email.com");
        System.out.println(cliente);
    }
}