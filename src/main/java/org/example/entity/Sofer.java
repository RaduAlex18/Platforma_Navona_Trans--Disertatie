package org.example.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "soferi")
public class Sofer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "cont_id", nullable = false, unique = true)
    private Cont cont;

    @ManyToOne(optional = false)
    @JoinColumn(name = "firma_transport_id", nullable = false)
    private FirmaTransport firmaTransport;

    @Column(nullable = false, length = 100)
    private String nume;

    @Column(nullable = false, length = 100)
    private String prenume;

    @Column(name = "data_nasterii", nullable = false)
    private LocalDate dataNasterii;

    @Column(nullable = false, unique = true, length = 13)
    private String cnp;

    @Column(nullable = false)
    private String domiciliu;

    public Sofer() {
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

    public FirmaTransport getFirmaTransport() {

        return firmaTransport;
    }

    public void setFirmaTransport(FirmaTransport firmaTransport) {

        this.firmaTransport = firmaTransport;
    }

    public String getNume() {

        return nume;
    }

    public void setNume(String nume) {

        this.nume = nume;
    }

    public String getPrenume() {

        return prenume;
    }

    public void setPrenume(String prenume) {

        this.prenume = prenume;
    }

    public LocalDate getDataNasterii() {

        return dataNasterii;
    }

    public void setDataNasterii(LocalDate dataNasterii) {

        this.dataNasterii = dataNasterii;
    }

    public String getCnp() {

        return cnp;
    }

    public void setCnp(String cnp) {

        this.cnp = cnp;
    }

    public String getDomiciliu() {
        return domiciliu;
    }

    public void setDomiciliu(String domiciliu) {

        this.domiciliu = domiciliu;
    }

}