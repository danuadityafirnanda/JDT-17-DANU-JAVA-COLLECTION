package com.indivaragroup.challenge.list.service;

import com.indivaragroup.challenge.list.data.FilmDataProvider;
import com.indivaragroup.challenge.list.model.Film;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Iterator;

public class FilmService {
    private final Map<String, Map<String, Map<String, Map<String, List<Film>>>>> catalog;
    private final Scanner scanner;

    public FilmService() {
        this.catalog = FilmDataProvider.getInitializedData();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Browse categories");
            System.out.println("2. Search film by code");
            System.out.println("3. Count film by category");
            System.out.println("0. Exit");
            System.out.print("Choose menu: ");
            String menuOption = scanner.nextLine();

            switch (menuOption) {
                case "1": browseCategories(); break;
                case "2": searchByAvCode(); break;
                case "3": countFilmsByCategory(); break;
                case "0": System.out.println("Exiting program"); return;
                default: System.out.println("Invalid option!");
            }
        }
    }

    private void browseCategories() {
        System.out.println("\n=== FILM CATEGORY ===");
        String level1Key = selectFromMap(catalog);
        if (level1Key == null) return;

        Map<String, Map<String, Map<String, List<Film>>>> level2Map = catalog.get(level1Key);
        if (level2Map.isEmpty()) { System.out.println("No sub-category available here."); return; }

        System.out.println("\n=== SUB CATEGORY: " + level1Key + " ===");
        String level2Key = selectFromMap(level2Map);
        if (level2Key == null) return;

        Map<String, Map<String, List<Film>>> level3Map = level2Map.get(level2Key);
        if (level3Map.isEmpty()) { System.out.println("No sub-sub-category available here."); return; }

        System.out.println("\n=== SUB SUB CATEGORY: " + level2Key + " ===");
        String level3Key = selectFromMap(level3Map);
        if (level3Key == null) return;

        Map<String, List<Film>> level4Map = level3Map.get(level3Key);
        if (level4Map.isEmpty()) { System.out.println("No level 4 available here."); return; }

        System.out.println("\n=== LEVEL 4: " + level3Key + " ===");
        String level4Key = selectFromMap(level4Map);
        if (level4Key == null) return;

        System.out.println("\n=== DATA FILM: " + level4Key + " ===");
        List<Film> films = level4Map.get(level4Key);
        displayFilms(films);
    }

    private <V> String selectFromMap(Map<String, V> map) {
        List<String> keys = new ArrayList<>(map.keySet());
        for (int i = 0; i < keys.size(); i++) {
            System.out.println((i + 1) + ". " + keys.get(i));
        }
        System.out.print("Choose (number): ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice > 0 && choice <= keys.size()) {
                return keys.get(choice - 1);
            }
        } catch (NumberFormatException ignored) {}

        System.out.println("Invalid option. Returning to main menu.");
        return null;
    }

    private void displayFilms(List<Film> films) {
        if (films == null || films.isEmpty()) {
            System.out.println("Film data is empty.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("No | Artist Name | AV Code | Release Date | Category | Sub Category");
        System.out.println("--------------------------------------------------------------------------------");

        Iterator<Film> iterator = films.iterator();
        int sequenceNumber = 1;

        while (iterator.hasNext()) {
            Film currentFilm = iterator.next();

            // Menggabungkan data menyamping dengan operator + dan pemisah " | "
            System.out.println(sequenceNumber++ + " | " +
                    currentFilm.getArtistName() + " | " +
                    currentFilm.getAvCode() + " | " +
                    currentFilm.getReleaseDate() + " | " +
                    currentFilm.getCategory() + " | " +
                    currentFilm.getSubCategory());
        }

        System.out.println("--------------------------------------------------------------------------------");
    }

    private void searchByAvCode() {
        System.out.print("\nEnter code to search: ");
        String searchKeyword = scanner.nextLine().toUpperCase();
        List<Film> searchResults = new ArrayList<>();

        for (Map<String, Map<String, Map<String, List<Film>>>> level2Map : catalog.values()) {
            for (Map<String, Map<String, List<Film>>> level3Map : level2Map.values()) {
                for (Map<String, List<Film>> level4Map : level3Map.values()) {
                    for (List<Film> filmList : level4Map.values()) {
                        for (Film currentFilm : filmList) {
                            if (currentFilm.getAvCode().equalsIgnoreCase(searchKeyword)) {
                                searchResults.add(currentFilm);
                            }
                        }
                    }
                }
            }
        }

        if (searchResults.isEmpty()) {
            System.out.println("Film with code '" + searchKeyword + "' not found.");
        } else {
            System.out.println("Film Found!");
            displayFilms(searchResults);
        }
    }

    private void countFilmsByCategory() {
        System.out.println("\n=== TOTAL FILM PER CATEGORY ===");
        for (Map.Entry<String, Map<String, Map<String, Map<String, List<Film>>>>> level1Entry : catalog.entrySet()) {
            String categoryName = level1Entry.getKey();
            int totalCount = 0;

            for (Map<String, Map<String, List<Film>>> level3Map : level1Entry.getValue().values()) {
                for (Map<String, List<Film>> level4Map : level3Map.values()) {
                    for (List<Film> filmList : level4Map.values()) {
                        totalCount += filmList.size();
                    }
                }
            }
            System.out.printf("- %s : %d films\n", categoryName, totalCount);
        }
    }
}