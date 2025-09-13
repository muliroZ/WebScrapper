package com.webscrapper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;

public class WebScrapper {
    public static void main(String[] args) {
        final String url = "https://www.lance.com.br";

        try {
            System.out.println("Conectando-se ao site " + url + "...");
            Document doc = Jsoup.connect(url)
                    .userAgent("MeuScraperBot-Teste/1.0")
                    .get();

            System.out.println("Extraindo as manchetes do dia...");
            Elements manchetes = doc.select("a.w-full");

            System.out.println("\n===== MANCHETES DO DIA (LANCE!) =====\n");
            int numeracao = 1;
            for (Element manchete : manchetes) {
                String titulo = manchete.text();
                String link = manchete.attr("href");
                if (!titulo.isEmpty()) {
                    System.out.println(numeracao + ". " + titulo + "\n--> " + link);
                    numeracao++;
                }
            }
            System.out.println("\n=================================");

        } catch (IOException e) {
            System.err.println("Erro de comunicação de rede. Verifique sua conexão de internet.");
        }
    }
}
