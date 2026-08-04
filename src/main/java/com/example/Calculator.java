package com.example;

/** A tiny calculator — the fixture's production surface. */
public class Calculator {
    public int add(int a, int b) {
        // CHANGED: now returns the product (production behavior changed).
        return a * b;
    }
}
