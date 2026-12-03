package org.example.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "produse")
public class Produs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nume;

    @Column(nullable = false)
    private Boolean adr = false;

    @Column(name = "nr_onu", length = 20)
    private String nrOnu;

    @Column(name = "grupa_pericol", length = 20)
    private String grupaPericol;

    @Column(name = "clasa_pericol", length = 20)
    private String clasaPericol;

    @ManyToMany(mappedBy = "produseTransportabile")
    private Set<Remorca> remorciCompatibile = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "clienti_produse",
            joinColumns = @JoinColumn(name = "produs_id"),
            inverseJoinColumns = @JoinColumn(name = "client_id")
    )
    private Set<Client> clienti = new HashSet<>();

    public Produs() {}

    public Long getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public Boolean getAdr() {
        return adr;
    }

    public void setAdr(Boolean adr) {
        this.adr = adr;
    }

    public String getNrOnu() {
        return nrOnu;
    }

    public void setNrOnu(String nrOnu) {
        this.nrOnu = nrOnu;
    }

    public String getGrupaPericol() {
        return grupaPericol;
    }

    public void setGrupaPericol(String grupaPericol) {
        this.grupaPericol = grupaPericol;
    }

    public String getClasaPericol() {
        return clasaPericol;
    }

    public void setClasaPericol(String clasaPericol) {
        this.clasaPericol = clasaPericol;
    }

    public Set<Remorca> getRemorciCompatibile() {
        return remorciCompatibile;
    }

    public void setRemorciCompatibile(Set<Remorca> remorciCompatibile) {
        this.remorciCompatibile = remorciCompatibile;
    }

    public Set<Client> getClienti() {
        return clienti;
    }

    public void setClienti(Set<Client> clienti) {
        this.clienti = clienti;
    }

}
