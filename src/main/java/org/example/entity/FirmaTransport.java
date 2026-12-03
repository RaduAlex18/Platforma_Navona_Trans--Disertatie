package org.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "firma_transport")
public class FirmaTransport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "cont_id", nullable = false, unique = true)
    private Cont cont;

    @Column(name = "nume_companie", nullable = false, length = 150)
    private String numeCompanie;

    @Column(nullable = false, unique = true, length = 30)
    private String cui;

    @Column(nullable = false)
    private String adresa;

    @Column(name = "licenta_de_transport", nullable = false, unique = true, length = 100)
    private String licentaDeTransport;

    public FirmaTransport() {
    }

    public Long getId() {

        return id;
    }

    public Cont getCont() {

        return cont;
    }

    public void setCont(Cont cont) {

        this.cont = cont;
    }

    public String getNumeCompanie() {

        return numeCompanie;
    }

    public void setNumeCompanie(String numeCompanie) {

        this.numeCompanie = numeCompanie;
    }

    public String getCui() {

        return cui;
    }

    public void setCui(String cui) {

        this.cui = cui;
    }

    public String getAdresa() {

        return adresa;
    }

    public void setAdresa(String adresa) {

        this.adresa = adresa;
    }

    public String getLicentaDeTransport() {

        return licentaDeTransport;
    }

    public void setLicentaDeTransport(String licentaDeTransport) {

        this.licentaDeTransport = licentaDeTransport;
    }

}
