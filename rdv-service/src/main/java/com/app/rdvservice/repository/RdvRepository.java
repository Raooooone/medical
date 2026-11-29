package com.app.rdvservice.repository;

import com.app.rdvservice.entity.Rdv;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface RdvRepository extends JpaRepository<Rdv,Integer> {
    Rdv findByPatientIdAndDateRdv(int patientId, LocalDateTime dateRdv);
    Rdv findByMedecinIdAndDateRdv(int medecinId, LocalDateTime dateRdv);
}
