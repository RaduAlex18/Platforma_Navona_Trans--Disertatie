package org.example.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "camioane")
public class Camion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // relatie 1-la-1 cu Soferi, permite NULL cand camionul nu are sofer alocat
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sofer_id", unique = true)
    private Sofer sofer;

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

    @Column(name = "latitudine_curenta")
    private Double latitudineCurenta;

    @Column(name = "longitudine_curenta")
    private Double longitudineCurenta;

    @Column(name = "viteza_curenta")
    private Double vitezaCurenta;

    @Column(name = "ultima_actualizare_gps")
    private LocalDateTime ultimaActualizareGps;

    @ManyToMany
    @JoinTable(
            name = "camioane_remorci",
            joinColumns = @JoinColumn(name = "camion_id"),
            inverseJoinColumns = @JoinColumn(name = "remorca_id")
    )
    private Set<Remorca> remorciCompatibile = new HashSet<>();

    public Camion() {}

    public Long getId() {
        return id; }

    public Sofer getSofer() {
        return sofer;
    }

    public void setSofer(Sofer sofer) {
        this.sofer = sofer;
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

    public Double getLatitudineCurenta() {
        return latitudineCurenta;
    }

    public void setLatitudineCurenta(Double latitudineCurenta) {
        this.latitudineCurenta = latitudineCurenta;
    }

    public Double getLongitudineCurenta() {
        return longitudineCurenta;
    }

    public void setLongitudineCurenta(Double longitudineCurenta) {
        this.longitudineCurenta = longitudineCurenta;
    }

    public Double getVitezaCurenta() {
        return vitezaCurenta;
    }

    public void setVitezaCurenta(Double vitezaCurenta) {
        this.vitezaCurenta = vitezaCurenta;
    }

    public LocalDateTime getUltimaActualizareGps() {
        return ultimaActualizareGps;
    }

    public void setUltimaActualizareGps(LocalDateTime ultimaActualizareGps) {
        this.ultimaActualizareGps = ultimaActualizareGps;
    }

    public Set<Remorca> getRemorciCompatibile() {
        return remorciCompatibile;
    }

    public void setRemorciCompatibile(Set<Remorca> remorciCompatibile) {
        this.remorciCompatibile = remorciCompatibile;
    }

}
