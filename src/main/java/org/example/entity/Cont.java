package org.example.entity;

import jakarta.persistence.*;
import org.example.enums.Rol_cont;
import java.time.LocalDateTime;

@Entity
@Table(name = "conturi")
public class Cont {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String parola;

    @Column(name = "data_si_ora_inregistrari", nullable = false, updatable = false)
    private LocalDateTime dataSiOraInregistrarii;

    @Column(name = "data_si_ora_ultimei_intrari")
    private LocalDateTime dataSiOraUltimeiIntrari;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Rol_cont rol;

    public Cont() {
    }

    @PrePersist
    protected void onCreate() {

        this.dataSiOraInregistrarii = LocalDateTime.now();
    }

    public Long getId() {

        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {

        this.username = username;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getParola() {

        return parola;
    }

    public void setParola(String parola) {

        this.parola = parola;
    }

    public LocalDateTime getDataSiOraInregistrarii() {

        return dataSiOraInregistrarii;
    }

    public LocalDateTime getDataSiOraUltimeiIntrari() {

        return dataSiOraUltimeiIntrari;
    }

    public void setDataSiOraUltimeiIntrari(LocalDateTime dataSiOraUltimeiIntrari) {
        this.dataSiOraUltimeiIntrari = dataSiOraUltimeiIntrari;
    }

    public Rol_cont getRol() {

        return rol;
    }

    public void setRol(Rol_cont rol) {

        this.rol = rol;
    }
}
