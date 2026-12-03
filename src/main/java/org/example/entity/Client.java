package org.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "clienti")
public class Client {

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

    @Column(name = "adresa_facturare", nullable = false)
    private String adresaFacturare;

    public Client() {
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

    public String getAdresaFacturare() {

        return adresaFacturare;
    }

    public void setAdresaFacturare(String adresaFacturare) {

        this.adresaFacturare = adresaFacturare;
    }

}
