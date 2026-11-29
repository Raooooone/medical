package com.app.patientservice.repository;

import com.app.patientservice.entity.Maladie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MaladieRepository extends JpaRepository<Maladie, Integer> {
    Optional<Maladie> findByNom(String nom);
}
