package org.example.entity;

import jakarta.persistence.*;
import org.example.enums.TipLocatie;

@Entity
@Table(name = "locatii")
public class Locatie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    rafinariile, depozitele proprii sau statiile de spalare nu apartin unui client
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @Enumerated(EnumType.STRING)
    @Column(name = "tip_locatie", nullable = false, length = 30)
    private TipLocatie tipLocatie;

    @Column(nullable = false, length = 120)
    private String nume;

    @Column(nullable = false, length = 60)
    private String tara;

    @Column(nullable = false, length = 60)
    private String judet;

    @Column(nullable = false, length = 80)
    private String localitate;

    @Column(nullable = false, length = 120)
    private String strada;

    @Column(name = "nr", length = 20)
    private String nr;

    public Locatie() {}

    public Long getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public TipLocatie getTipLocatie() {
        return tipLocatie;
    }

    public void setTipLocatie(TipLocatie tipLocatie) {
        this.tipLocatie = tipLocatie;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getTara() {
        return tara;
    }

    public void setTara(String tara) {
        this.tara = tara;
    }

    public String getJudet() {
        return judet;
    }

    public void setJudet(String judet) {
        this.judet = judet;
    }

    public String getLocalitate() {
        return localitate;
    }

    public void setLocalitate(String localitate) {
        this.localitate = localitate;
    }

    public String getStrada() {
        return strada;
    }

    public void setStrada(String strada) {
        this.strada = strada;
    }

    public String getNr() {
        return nr;
    }

    public void setNr(String nr) {
        this.nr = nr;
    }

}
