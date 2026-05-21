package com.transformation.numerique.entity;

public enum Grade {
    JUNIOR(75000, 1),
    SENIOR(500000, 2),
    MANAGER(1000000,3 ),
    ASSOCIE(2000000, 4);

    private final long tjmDefaut;
    private final int niveau;

    Grade(long tjmDefaut, int niveau) {
        this.tjmDefaut = tjmDefaut;
        this.niveau = niveau;
    }

    public long getTjmDefaut() {
        return tjmDefaut;
    }

    public int getNiveau() {
        return niveau;
    }
}
