package com.transformation.numerique.entity;

public enum Grade {
    JUNIOR(75000),
    SENIOR(500000),
    MANAGER(1000000),
    ASSOCIE(2000000);

    private final long tjmDefaut;

    Grade(long tjmDefaut) {
        this.tjmDefaut = tjmDefaut;
    }

    public long getTjmDefaut() {
        return tjmDefaut;
    }
}
