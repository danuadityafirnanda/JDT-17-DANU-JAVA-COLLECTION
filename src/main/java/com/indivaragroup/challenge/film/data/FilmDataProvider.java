package com.indivaragroup.challenge.film.data;

import com.indivaragroup.challenge.film.model.Film;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FilmDataProvider {

    public static Map<String, Map<String, Map<String, Map<String, List<Film>>>>> getInitializedData() {
        Map<String, Map<String, Map<String, Map<String, List<Film>>>>> catalog = new LinkedHashMap<>();

        addFilm(catalog, "TEEN YO", "SCHOOL GIRL", "UNIFORM", "SUMMER EDITION",
                new Film("Artist A", "ABX-001", LocalDate.of(2026, 1, 15), "TEEN YO", "SUMMER EDITION"));
        addFilm(catalog, "TEEN YO", "SCHOOL GIRL", "UNIFORM", "SUMMER EDITION",
                new Film("Artist B", "ABX-002", LocalDate.of(2026, 2, 20), "TEEN YO", "SUMMER EDITION"));

        addFilm(catalog, "TEEN YO", "SCHOOL GIRL", "CASUAL", "WEEKEND EDITION",
                new Film("Artist C", "ABX-003", LocalDate.of(2026, 3, 5), "TEEN YO", "WEEKEND EDITION"));
        addFilm(catalog, "TEEN YO", "SCHOOL GIRL", "CASUAL", "WEEKEND EDITION",
                new Film("Artist D", "ABX-004", LocalDate.of(2026, 4, 12), "TEEN YO", "WEEKEND EDITION"));

        addFilm(catalog, "TEEN YO", "COLLEGE", "FRESHMAN", "DEBUT 2026",
                new Film("Artist E", "ABX-005", LocalDate.of(2026, 3, 10), "TEEN YO", "DEBUT 2026"));
        addFilm(catalog, "TEEN YO", "COLLEGE", "FRESHMAN", "DEBUT 2026",
                new Film("Artist F", "ABX-006", LocalDate.of(2026, 4, 15), "TEEN YO", "DEBUT 2026"));

        addFilm(catalog, "TEEN YO", "COLLEGE", "SENIOR", "GRADUATION SPECIAL",
                new Film("Artist G", "ABX-007", LocalDate.of(2026, 5, 20), "TEEN YO", "GRADUATION SPECIAL"));
        addFilm(catalog, "TEEN YO", "COLLEGE", "SENIOR", "GRADUATION SPECIAL",
                new Film("Artist H", "ABX-008", LocalDate.of(2026, 6, 25), "TEEN YO", "GRADUATION SPECIAL"));

        addFilm(catalog, "BEAUTIFUL GIRL", "OFFICE WORKER", "SECRETARY", "NIGHT SHIFT",
                new Film("Artist I", "BTY-001", LocalDate.of(2026, 4, 15), "BEAUTIFUL GIRL", "NIGHT SHIFT"));
        addFilm(catalog, "BEAUTIFUL GIRL", "OFFICE WORKER", "MANAGER", "BUSINESS TRIP",
                new Film("Artist J", "BTY-002", LocalDate.of(2026, 6, 10), "BEAUTIFUL GIRL", "BUSINESS TRIP"));

        addFilm(catalog, "VIRAL", "IDOL", "CONCERT", "BACKSTAGE",
                new Film("Artist K", "VRL-001", LocalDate.of(2026, 9, 20), "VIRAL", "BACKSTAGE"));
        addFilm(catalog, "VIRAL", "ACTRESS", "DRAMA", "BEHIND THE SCENE",
                new Film("Artist L", "VRL-002", LocalDate.of(2026, 11, 15), "VIRAL", "BEHIND THE SCENE"));

        return catalog;
    }

    private static void addFilm(Map<String, Map<String, Map<String, Map<String, List<Film>>>>> catalog,
                                String level1, String level2, String level3, String level4, Film film) {
        catalog.computeIfAbsent(level1, k -> new LinkedHashMap<>())
                .computeIfAbsent(level2, k -> new LinkedHashMap<>())
                .computeIfAbsent(level3, k -> new LinkedHashMap<>())
                .computeIfAbsent(level4, k -> new ArrayList<>())
                .add(film);
    }
}