package com.app.rdvservice.clients;

import com.app.rdvservice.model.Patient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PATIENT-SERVICE")
public interface PatientRestClient {

    @GetMapping("/api/patient/{id}")
    Patient getPatientById(@PathVariable int id);
}
