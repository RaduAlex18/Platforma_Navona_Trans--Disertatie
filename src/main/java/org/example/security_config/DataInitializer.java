package org.example.security_config;

import org.example.entity.Cont;
import org.example.entity.FirmaTransport;
import org.example.enums.Rol_cont;
import org.example.repository.ContRepository;
import org.example.repository.FirmaTransportRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ContRepository contRepository;
    private final FirmaTransportRepository firmaTransportRepository;

    public DataInitializer(ContRepository contRepository,
                           FirmaTransportRepository firmaTransportRepository) {
        this.contRepository = contRepository;
        this.firmaTransportRepository = firmaTransportRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (contRepository.count() == 0) {
            Cont contFirma = new Cont();
            contFirma.setUsername("navonatrans");
            contFirma.setEmail("navonatr@yahoo.com");
            // passwordEncoder.encode(...) cand adaug Spring Security
            contFirma.setParola("parola_initiala");
            contFirma.setRol(Rol_cont.FIRMA_TRANSPORT);

            Cont contSalvat = contRepository.save(contFirma);

            FirmaTransport firma = new FirmaTransport();
            firma.setCont(contSalvat);
            firma.setNumeCompanie("Navona Trans SRL");
            firma.setCui("RO15296509");
            firma.setAdresa("Adresa sediu Navona Trans");
            firma.setLicentaDeTransport("LT-000001");

            firmaTransportRepository.save(firma);
        }
    }
}
