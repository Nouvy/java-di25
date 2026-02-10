package com.test.di25;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        RestaurantDao dao = new RestaurantDao();
        RestaurantConsole restaurantConsole = new RestaurantConsole(dao);

        try {
            IO.println("=== MENU PRINCIPAL ===\n");

            boolean continuer = true;
            while (continuer) {
                afficherMenuPrincipal();
                String choix = IO.readln();

                switch (choix) {
                    case "1" -> InitDatabase.init();
                    case "2" -> restaurantConsole.run();
                    case "3" -> gestionTables();
                    case "0" -> {
                        continuer = false;
                        System.out.println("Au revoir.");
                    }
                    default -> System.out.println("Choix invalide. Réessayez.\n");
                }
            }
        } finally {
            dao.close();
        }
    }

    private static void afficherMenuPrincipal() {
        System.out.println("\n--- Menu principal ---");
        System.out.println("1. Générer des données de test (Faker)");
        System.out.println("2. Gestion des restaurants");
        System.out.println("3. Gestion des tables");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private static void gestionTables() {
        System.out.println("Gestion des tables : à venir.\n");
    }
}
