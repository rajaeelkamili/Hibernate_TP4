package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Classe utilitaire Hibernate — gère la création unique de SessionFactory.
 *
 * Le bloc statique initialise la SessionFactory au premier chargement de la classe.
 * SessionFactory est thread-safe et doit être créée une seule fois
 * pour toute l'application (pattern Singleton implicite).
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            // Lit hibernate.cfg.xml depuis le classpath et construit la SessionFactory
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Échec de la création de SessionFactory : " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Retourne l'instance unique de SessionFactory.
     * Utilisée par tous les services pour ouvrir des sessions.
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
