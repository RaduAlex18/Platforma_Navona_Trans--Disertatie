package org.example.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "remorci")
public class Remorca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "firma_transport_id", nullable = false)
    private FirmaTransport firmaTransport;

    @Column(nullable = false, length = 50)
    private String marca;

    @Column(nullable = false, length = 50)
    private String model;

    @Column(name = "an_fabricatie")
    private Integer anFabricatie;

    @Column(name = "nr_inmatriculare", nullable = false, unique = true, length = 20)
    private String nrInmatriculare;

    @Column(name = "serie_sasiu", nullable = false, unique = true, length = 30)
    private String serieSasiu;

    @Column(name = "nr_km")
    private Double nrKm;

    @Column(name = "capacitate_litri", nullable = false)
    private Double capacitateLitri;

    @ManyToMany(mappedBy = "remorciCompatibile")
    private Set<Camion> camioaneCompatibile = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "remorci_produse",
            joinColumns = @JoinColumn(name = "remorca_id"),
            inverseJoinColumns = @JoinColumn(name = "produs_id")
    )
    private Set<Produs> produseTransportabile = new HashSet<>();

    public Remorca() {}

    public Long getId() {
        return id;
    }

    public FirmaTransport getFirmaTransport() {
        return firmaTransport;
    }

    public void setFirmaTransport(FirmaTransport firmaTransport) {
        this.firmaTransport = firmaTransport;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getAnFabricatie() {
        return anFabricatie;
    }

    public void setAnFabricatie(Integer anFabricatie) {
        this.anFabricatie = anFabricatie;
    }

    public String getNrInmatriculare() {
        return nrInmatriculare;
    }

    public void setNrInmatriculare(String nrInmatriculare) {
        this.nrInmatriculare = nrInmatriculare;
    }

    public String getSerieSasiu() {
        return serieSasiu;
    }

    public void setSerieSasiu(String serieSasiu) {
        this.serieSasiu = serieSasiu;
    }

    public Double getNrKm() {
        return nrKm;
    }

    public void setNrKm(Double nrKm) {
        this.nrKm = nrKm;
    }

    public Double getCapacitateLitri() {
        return capacitateLitri;
    }

    public void setCapacitateLitri(Double capacitateLitri) {
        this.capacitateLitri = capacitateLitri;
    }

    public Set<Camion> getCamioaneCompatibile() {
        return camioaneCompatibile;
    }

    public void setCamioaneCompatibile(Set<Camion> camioaneCompatibile) {
        this.camioaneCompatibile = camioaneCompatibile;
    }

    public Set<Produs> getProduseTransportabile() {
        return produseTransportabile;
    }

    public void setProduseTransportabile(Set<Produs> produseTransportabile) {
        this.produseTransportabile = produseTransportabile;
    }

}
