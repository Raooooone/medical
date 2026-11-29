package com.app.patientservice.repository;

import com.app.patientservice.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    Optional<Patient> findByTel(Integer tel);
    Optional<Patient> findByIdAndMaladiesId(Integer id, Integer maladiesId);
    List<Patient> findByMaladiesNom(String nom);

    //@EntityGraph(attributePaths = {"maladies"})
    //List<Patient> findAll();
}
