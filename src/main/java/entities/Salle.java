package entities;

import javax.persistence.*;
import java.util.List;

/**
 * Entité JPA représentant une salle.
 * Une salle contient plusieurs machines (relation OneToMany).
 *
 * @Table(name = "salles") : le nom de la table en base sera "salles"
 * @OneToMany(fetch = EAGER) : les machines sont chargées immédiatement avec la salle
 */
@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    // ── Constructeurs ────────────────────────────────────────────────────
    public Salle() {}

    public Salle(String code) {
        this.code = code;
    }

    // ── Getters / Setters ────────────────────────────────────────────────
    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }

    public String getCode()             { return code; }
    public void setCode(String code)    { this.code = code; }

    public List<Machine> getMachines()              { return machines; }
    public void setMachines(List<Machine> machines) { this.machines = machines; }

    @Override
    public String toString() {
        return "Salle{id=" + id + ", code='" + code + "'}";
    }
}
