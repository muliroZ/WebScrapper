# WebScraper

Este projeto é um simples web scrapper em Java que utiliza a biblioteca Jsoup para extrair as manchetes do site [Lance!](https://www.lance.com.br).

## Funcionalidades
- Conecta-se ao site do Lance!
- Extrai e exibe as manchetes do dia com seus respectivos links.

## Requisitos
- Java 8 ou superior
- [Jsoup](https://jsoup.org/) (adicione ao classpath)

## Como executar
1. Clone ou baixe este repositório.
2. Certifique-se de que o Jsoup está no classpath do seu projeto.
3. Compile o projeto:
   ```bash
   javac -cp jsoup-1.16.1.jar src/main/java/com/webscrapper/WebScrapper.java
   ```
4. Execute o programa:
   ```bash
   java -cp .;jsoup-1.16.1.jar src/main/java/com/webscrapper/WebScrapper
   ```

## Observações
- O seletor CSS utilizado pode precisar de ajustes caso o layout do site mude.
- Este projeto é apenas para fins educacionais.
- O site pode ser alterado, porém, deve se ter atenção pois o seletor CSS geralmente é diferente em cada site.

## Licença
Sob a licensa MIT

##
Feito por [Murilo Andrade](https://github.com/muliroZ)