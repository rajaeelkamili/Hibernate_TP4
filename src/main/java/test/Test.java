package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;

import java.util.Date;
import java.util.List;

/**
 * Classe de test principale — vérifie que la persistance fonctionne.
 *
 * Ce que fait cette classe :
 *   1. Crée et insère deux salles en base
 *   2. Crée et insère deux machines associées aux salles
 *   3. Affiche toutes les salles et leurs machines (via FetchType.EAGER)
 *   4. Utilise findBetweenDate pour filtrer les machines par date
 *
 * Pour lancer :
 *   - IntelliJ : clic droit → Run 'Test.main()'
 *   - Maven    : mvn exec:java
 *
 * Pré-requis : MySQL lancé avec une base "base" accessible
 *   (voir hibernate.cfg.xml pour les paramètres de connexion)
 */
public class Test {

    public static void main(String[] args) {

        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        // ── 1. Création de salles ─────────────────────────────────────────
        System.out.println("=== Création des salles ===");
        Salle salle1 = new Salle("A1");
        Salle salle2 = new Salle("B2");
        System.out.println("Salle A1 créée : " + salleService.create(salle1));
        System.out.println("Salle B2 créée : " + salleService.create(salle2));

        // ── 2. Création de machines ───────────────────────────────────────
        System.out.println("\n=== Création des machines ===");
        Salle s1 = salleService.findById(salle1.getId());
        Salle s2 = salleService.findById(salle2.getId());

        Machine machine1 = new Machine("M123", new Date(), s1);
        Machine machine2 = new Machine("M124", new Date(), s2);
        System.out.println("Machine M123 créée : " + machineService.create(machine1));
        System.out.println("Machine M124 créée : " + machineService.create(machine2));

        // ── 3. Affichage de toutes les salles et leurs machines ───────────
        System.out.println("\n=== Toutes les salles et leurs machines ===");
        for (Salle salle : salleService.findAll()) {
            System.out.println("Salle : " + salle.getCode());
            if (salle.getMachines() != null) {
                for (Machine machine : salle.getMachines()) {
                    System.out.println("  └─ Machine : " + machine.getRef()
                            + " | achetée le : " + machine.getDateAchat());
                }
            }
        }

        // ── 4. Recherche par intervalle de dates ──────────────────────────
        System.out.println("\n=== Machines achetées ces 30 derniers jours ===");
        // d1 = il y a 30 jours, d2 = aujourd'hui
        Date d2 = new Date();
        Date d1 = new Date(d2.getTime() - (long) 30 * 24 * 60 * 60 * 1000);

        List<Machine> machines = machineService.findBetweenDate(d1, d2);
        if (machines == null || machines.isEmpty()) {
            System.out.println("Aucune machine trouvée dans cette période.");
        } else {
            for (Machine m : machines) {
                System.out.println("  " + m.getRef() + " — achetée le " + m.getDateAchat());
            }
        }
    }
}
