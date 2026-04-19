package entities;

import javax.persistence.*;
import java.util.Date;

/**
 * Entité JPA représentant une machine.
 * Une machine appartient à une salle (relation ManyToOne).
 *
 * Deux requêtes nommées sont définies :
 *   - "findBetweenDate"       : requête HQL  (utilisée dans MachineService)
 *   - "findBetweenDateNative" : requête SQL native (alternative)
 */
@Entity
@NamedNativeQuery(
    name        = "findBetweenDateNative",
    query       = "SELECT * FROM machine WHERE dateAchat BETWEEN :d1 AND :d2",
    resultClass = Machine.class
)
@NamedQuery(
    name  = "findBetweenDate",
    query = "FROM Machine WHERE dateAchat BETWEEN :d1 AND :d2"
)
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String ref;

    /**
     * @Temporal(DATE) : stocke uniquement la date (YYYY-MM-DD),
     * sans l'heure — correspond au type DATE en SQL.
     */
    @Temporal(TemporalType.DATE)
    private Date dateAchat;

    /**
     * @ManyToOne : plusieurs machines peuvent appartenir à une même salle.
     * Génère automatiquement une colonne "salle_id" (clé étrangère).
     */
    @ManyToOne
    private Salle salle;

    // ── Constructeurs ────────────────────────────────────────────────────
    public Machine() {}

    public Machine(String ref, Date dateAchat, Salle salle) {
        this.ref       = ref;
        this.dateAchat = dateAchat;
        this.salle     = salle;
    }

    // ── Getters / Setters ────────────────────────────────────────────────
    public int getId()              { return id; }
    public void setId(int id)       { this.id = id; }

    public String getRef()          { return ref; }
    public void setRef(String ref)  { this.ref = ref; }

    public Date getDateAchat()                  { return dateAchat; }
    public void setDateAchat(Date dateAchat)    { this.dateAchat = dateAchat; }

    public Salle getSalle()             { return salle; }
    public void setSalle(Salle salle)   { this.salle = salle; }

    @Override
    public String toString() {
        return "Machine{id=" + id + ", ref='" + ref + "', dateAchat=" + dateAchat + "}";
    }
}
