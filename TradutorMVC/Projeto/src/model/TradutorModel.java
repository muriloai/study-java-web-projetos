package model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class TradutorModel {
    private final Map<String, String> dicionario = new HashMap<>();

    public TradutorModel(InputStream arquivoPalavras) throws IOException {
        if (arquivoPalavras == null) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(arquivoPalavras, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split("=", 2);
                if (partes.length == 2) {
                    dicionario.put(partes[0].trim().toLowerCase(), partes[1].trim());
                }
            }
        }
    }

    public String traduzir(String palavra) {
        if (palavra == null || palavra.trim().isEmpty()) {
            return "";
        }

        String limpa = palavra.trim();
        return dicionario.getOrDefault(limpa.toLowerCase(), limpa);
    }
}
