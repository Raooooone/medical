package com.app.rdvservice.controller;

import com.app.rdvservice.clients.MedecinRestClient;
import com.app.rdvservice.clients.PatientRestClient;
import com.app.rdvservice.entity.Rdv;
import com.app.rdvservice.model.Medecin;
import com.app.rdvservice.model.Patient;
import com.app.rdvservice.service.IServiceRdv;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rdv/")
@AllArgsConstructor
public class RdvRestController {

    private final IServiceRdv iServiceRdv;
    private final PatientRestClient patientRestClient;
    private final MedecinRestClient medecinRestClient;

    @GetMapping
    public List<Rdv> findAll() {
        List<Rdv> rdvs = iServiceRdv.getAllRdv();
        for (Rdv rdv : rdvs) {
            rdv.setPatient(patientRestClient.getPatientById(rdv.getPatientId()));
            rdv.setMedecin(medecinRestClient.getMedecinById(rdv.getMedecinId()));
        }
        return rdvs;
    }

    @GetMapping("{id}")
    public Rdv getById(@PathVariable int id) {
        Rdv rdv = iServiceRdv.getRdvById(id);
        if (rdv != null) {
            Patient patient = patientRestClient.getPatientById(rdv.getPatientId());
            Medecin medecin = medecinRestClient.getMedecinById(rdv.getMedecinId());
            rdv.setPatient(patient);
            rdv.setMedecin(medecin);
        }
        return rdv;
    }

    @PostMapping("add")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Rdv Added",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Rdv.class))),
            @ApiResponse(responseCode = "409", description = "Rdv not added",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "String"))
            )
    })
    public ResponseEntity<?> addRdv(@RequestBody Rdv rdv) {
        Rdv rdv1 = iServiceRdv.ajoutRdv(rdv);
        if (rdv1 != null) {
            return new ResponseEntity<>(rdv1, HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Le Rdv n'a pas été ajouté", HttpStatus.CONFLICT);
    }
}