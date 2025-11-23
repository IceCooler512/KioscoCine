package org.example;

/**
 * Esta es una clase "wrapper" (envoltorio).
 * Su único propósito es lanzar la aplicación JavaFX principal (App.java)
 * de una manera que funcione correctamente al ser empaquetada en un JAR.
 */
public class Main {
    public static void main(String[] args) {
        // Llama al 'main' de tu clase App
        App.main(args);
    }
}