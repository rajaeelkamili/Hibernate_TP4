import entities.Salle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.SalleService;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests JUnit 4 pour SalleService.
 *
 * @Before  : exécuté avant chaque test  — crée une salle en base
 * @After   : exécuté après chaque test  — nettoie la base
 * @Test    : méthode de test unitaire
 *
 * Pré-requis : MySQL lancé avec la base "base" configurée
 *              dans hibernate.cfg.xml
 */
public class SalleServiceTest {

    private SalleService salleService;
    private Salle salle;

    @Before
    public void setUp() {
        salleService = new SalleService();
        salle = new Salle();
        salle.setCode("A101");
        // Persiste la salle — son id est peuplé automatiquement après save()
        salleService.create(salle);
    }

    @After
    public void tearDown() {
        // Nettoyage : supprime la salle si elle existe encore en base
        Salle found = salleService.findById(salle.getId());
        if (found != null) {
            salleService.delete(found);
        }
    }

    @Test
    public void testCreate() {
        // Après create(), l'id doit être non nul (généré par MySQL)
        assertTrue("La salle doit avoir un id > 0 après création", salle.getId() > 0);
    }

    @Test
    public void testFindById() {
        Salle found = salleService.findById(salle.getId());
        assertNotNull("findById doit retourner la salle", found);
        assertEquals("Le code doit correspondre", salle.getCode(), found.getCode());
    }

    @Test
    public void testUpdate() {
        salle.setCode("B202");
        boolean result = salleService.update(salle);
        assertTrue("update() doit retourner true", result);

        Salle updated = salleService.findById(salle.getId());
        assertEquals("Le code mis à jour doit être B202", "B202", updated.getCode());
    }

    @Test
    public void testDelete() {
        boolean result = salleService.delete(salle);
        assertTrue("delete() doit retourner true", result);

        Salle found = salleService.findById(salle.getId());
        assertNull("La salle ne doit plus exister après suppression", found);
    }

    @Test
    public void testFindAll() {
        List<Salle> salles = salleService.findAll();
        assertNotNull("La liste ne doit pas être null", salles);
        assertTrue("La liste doit contenir au moins la salle créée", salles.size() > 0);
    }
}
