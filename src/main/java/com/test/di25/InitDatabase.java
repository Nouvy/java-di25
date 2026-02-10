package com.test.di25;

import net.datafaker.Faker;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Locale;

/**
 * Génère des données de test (restaurants + tables) avec Faker.
 */
public class InitDatabase {

    public static void init() {
        System.out.println("Démarrage de Hibernate ...");
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Restaurant.class)
                .addAnnotatedClass(Table.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            session.beginTransaction();
            session.getTransaction().commit();
            System.out.println("Tables créées avec succès !");
        } finally {

        }

        session.beginTransaction();
        Faker faker = new Faker(new Locale("fr"));

        for (int i = 0; i < 1000; i++) {
            Restaurant restaurant = new Restaurant();
            restaurant.setNom(faker.restaurant().name());
            restaurant.setAdresse(faker.address().streetAddress());
            restaurant.setCodePostal(faker.address().zipCode());
            restaurant.setVille(faker.address().city());

            for (int j = 1; j < i; j++) {
                Table table = new Table();
                table.setNumero(j);
                table.setPlaces(faker.number().numberBetween(2, 30));
                restaurant.addTable(table);
            }

            session.persist(restaurant);
        }

        session.getTransaction().commit();
        System.out.println("1000 restaurants (avec tables) générés.");
        session.close();
        factory.close();
    }
}
