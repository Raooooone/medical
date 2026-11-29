package com.app.patientservice.service;

import com.app.patientservice.dto.PatientDTO;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface IServicePatient {
    PatientDTO ajouterPatient(PatientDTO patientDTO);
    Page<PatientDTO> getAllPatients(int  page, int size);
    Optional<PatientDTO> getPatientById(int id);
    PatientDTO addMaladieToPatient(int patientId, int maladieId);
}
