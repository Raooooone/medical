package com.app.medecinservice.service;

import com.app.medecinservice.entity.Medecin;
import com.app.medecinservice.repository.MedecinRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceMedecin implements IServiceMedecin {
    MedecinRepository medecinRepository;
    @Override
    public Medecin ajouterMedecin(Medecin medecin) {
        return medecinRepository.save(medecin);
    }

    @Override
    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }

    @Override
    public Medecin getMedecinById(int id) {
        return medecinRepository.findById(id).orElse(null);
    }
}
