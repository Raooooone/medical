package com.app.patientservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PatientDTO {
    private Long id;
    private String nom;
    private String prenom;
    private Integer age;
    private Integer tel;
    private List<String> maladies;
}
