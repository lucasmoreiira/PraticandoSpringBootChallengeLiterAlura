package com.example.demo.model;

public enum Idioma {

    es("es"),
    en("en"),
    fr("fr"),
    pt("pt");

    private String idioma;

    Idioma(String texto) {
        this.idioma = texto;
    }

    public static String findIdioma(String texto) {
        for (Idioma i : Idioma.values()) {
            if (i.idioma.equalsIgnoreCase(texto)) {
                return i.toString();
            }
        }
            throw new IllegalArgumentException("Nenhum idioma encontrado");
    }
}