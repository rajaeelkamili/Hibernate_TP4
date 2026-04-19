import entities.Machine;
import entities.Salle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.MachineService;
import services.SalleService;

import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests JUnit 4 pour MachineService.
 *
 * setUp() crée une salle ET une machine avant chaque test.
 * tearDown() supprime la machine puis la salle après chaque test.
 * L'ordre de suppression est important (contrainte de clé étrangère).
 */
public class MachineServiceTest {

    private MachineService machineService;
    private SalleService salleService;
    private Machine machine;
    private Salle salle;

    @Before
    public void setUp() {
        machineService = new MachineService();
        salleService   = new SalleService();

        // Crée et persiste une salle de support
        salle = new Salle("A101");
        salleService.create(salle);

        // Crée et persiste une machine liée à cette salle
        machine = new Machine();
        machine.setRef("MACH-001");
        machine.setDateAchat(new Date());
        machine.setSalle(salle);
        machineService.create(machine);
    }

    @After
    public void tearDown() {
        // Supprimer machine d'abord (clé étrangère vers salle)
        Machine foundMachine = machineService.findById(machine.getId());
        if (foundMachine != null) {
            machineService.delete(foundMachine);
        }
        // Puis supprimer la salle
        Salle foundSalle = salleService.findById(salle.getId());
        if (foundSalle != null) {
            salleService.delete(foundSalle);
        }
    }

    @Test
    public void testCreate() {
        assertTrue("La machine doit avoir un id > 0 après création", machine.getId() > 0);
    }

    @Test
    public void testFindById() {
        Machine found = machineService.findById(machine.getId());
        assertNotNull("findById doit retourner la machine", found);
        assertEquals("La référence doit correspondre", machine.getRef(), found.getRef());
    }

    @Test
    public void testUpdate() {
        machine.setRef("MACH-002");
        boolean result = machineService.update(machine);
        assertTrue("update() doit retourner true", result);

        Machine updated = machineService.findById(machine.getId());
        assertEquals("La référence mise à jour doit être MACH-002", "MACH-002", updated.getRef());
    }

    @Test
    public void testDelete() {
        boolean result = machineService.delete(machine);
        assertTrue("delete() doit retourner true", result);

        Machine found = machineService.findById(machine.getId());
        assertNull("La machine ne doit plus exister après suppression", found);
    }

    @Test
    public void testFindAll() {
        List<Machine> machines = machineService.findAll();
        assertNotNull("La liste ne doit pas être null", machines);
        assertTrue("La liste doit contenir au moins la machine créée", machines.size() > 0);
    }

    @Test
    public void testFindBetweenDate() {
        // Intervalle : hier → aujourd'hui
        // La machine a été créée avec new Date() dans setUp(), elle doit apparaître
        Date d2 = new Date();
        Date d1 = new Date(d2.getTime() - 86_400_000L); // - 1 jour en ms

        List<Machine> machines = machineService.findBetweenDate(d1, d2);
        assertNotNull("La liste ne doit pas être null", machines);
        assertTrue("La machine créée aujourd'hui doit être dans les résultats",
                machines.size() > 0);
    }
}
