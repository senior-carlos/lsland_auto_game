package com.arigin.models.service.jsonservice;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ParsingFromSite {

    private static final String USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
                    "(KHTML, like Gecko) Chrome/123.0.0.0 Safari/537.36";

    private final String linkToSite;
    private final String[][] parsedArraysOfPossibilityOfEating;
    private final String[][] parsedArraysOfCharacteristicsOfEntity;

    public ParsingFromSite(String linkToSite) {
        this.linkToSite = linkToSite;

        Document doc = loadDocument();
        Elements tables = doc.select("table");
        if (tables.size() < 2) {
            throw new IllegalStateException("Expected at least 2 tables on " + linkToSite
                    + ", found " + tables.size());
        }

        this.parsedArraysOfPossibilityOfEating =
                parseTable(tables.get(0), "possibilityOfEating");
        this.parsedArraysOfCharacteristicsOfEntity =
                parseCharacteristicsTable(tables.get(1));
    }

    public String[][] getParsedArraysOfPossobillityOfEating() {
        return parsedArraysOfPossibilityOfEating;
    }

    public String[][] getParsedArraysOfCharacteristicsOfEntity() {
        return parsedArraysOfCharacteristicsOfEntity;
    }

    private Document loadDocument() {
        try {
            return Jsoup.connect(linkToSite)
                    .userAgent(USER_AGENT)
                    .get();
        } catch (IOException e) {
            throw new RuntimeException("Cannot load " + linkToSite, e);
        }
    }

    /**
     * Парсит таблицу в прямоугольный String[rows][cols].
     * Первая строка — заголовки (сдвинуты на 1, т.к. в первой ячейке пусто).
     */
    private String[][] parseTable(Element table, String tableName) {
        Elements rows = table.select("tr");
        if (rows.isEmpty()) {
            throw new IllegalStateException("Table '" + tableName + "' has no rows");
        }

        List<String[]> data = new ArrayList<>();
        for (int r = 0; r < rows.size(); r++) {
            String text = rows.get(r).text().trim();
            String[] cells = text.isEmpty() ? new String[0] : text.split("\\s+");
            data.add(cells);
        }

        int maxCols = 0;
        for (String[] row : data) {
            maxCols = Math.max(maxCols, row.length);
        }

        String[][] result = new String[data.size()][maxCols];
        for (int r = 0; r < data.size(); r++) {
            String[] row = data.get(r);
            if (r == 0) {
                // заголовок: первая ячейка пустая, значения сдвинуты на 1
                for (int c = 0; c < row.length; c++) {
                    result[r][c + 1] = row[c];
                }
            } else {
                System.arraycopy(row, 0, result[r], 0, row.length);
            }
        }
        return result;
    }

    /**
     * Таблица характеристик: 0-я колонка — название животного,
     * далее колонки weight, maxCountOfMovesOnField, velocity, eatToFull.
     */
    private String[][] parseCharacteristicsTable(Element table) {
        String[][] raw = parseTable(table, "characteristicsOfEntity");

        // Проверяем, что в первой строке ровно 4 характеристики
        if (raw[0].length < 5) {
            throw new IllegalStateException(
                    "Characteristics table has too few columns: " + raw[0].length);
        }

        // Нормализуем заголовки: убираем пустую первую ячейку
        String[][] result = new String[raw.length][5];
        result[0][0] = null;
        result[0][1] = "weight";
        result[0][2] = "maxCountOfMovesOnField";
        result[0][3] = "velocity";
        result[0][4] = "eatToFull";

        for (int r = 1; r < raw.length; r++) {
            for (int c = 0; c < 5 && c < raw[r].length; c++) {
                result[r][c] = raw[r][c];
            }
        }
        return result;
    }
}