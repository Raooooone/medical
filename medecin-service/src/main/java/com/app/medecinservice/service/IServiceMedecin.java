package com.app.medecinservice.service;

import com.app.medecinservice.entity.Medecin;

import java.util.List;

public interface IServiceMedecin {
    Medecin ajouterMedecin(Medecin medecin);
    List<Medecin> getAllMedecins();

    Medecin getMedecinById(int id);
}
