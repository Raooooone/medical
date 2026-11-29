package com.app.rdvservice.service;

import com.app.rdvservice.entity.Rdv;
import com.app.rdvservice.repository.RdvRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ServiceRdv implements IServiceRdv {
    RdvRepository rdvRepository;

    @Override
    public Rdv ajoutRdv(Rdv rdv) {
        Rdv rdv1 = rdvRepository.findByPatientIdAndDateRdv(rdv.getPatientId(), rdv.getDateRdv());
        Rdv rdv2 = rdvRepository.findByMedecinIdAndDateRdv(rdv.getMedecinId(), rdv.getDateRdv());

        if (rdv1 == null && rdv2 == null) {
            return rdvRepository.save(rdv);
        }
        return null;
    }

    @Override
    public List<Rdv> getAllRdv() {
        return rdvRepository.findAll();
    }

    @Override
    public Rdv getRdvById(int id) {
        return rdvRepository.findById(id).orElse(null);
    }
}
