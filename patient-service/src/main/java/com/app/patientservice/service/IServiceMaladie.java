package com.app.patientservice.service;

import com.app.patientservice.entity.Maladie;

import java.util.List;

public interface IServiceMaladie {
    public Maladie addMaladie(Maladie maladie);
    public List<Maladie> getAllMaladies();
    public Maladie getMaladieById(int id);
    public Maladie getMaladieByNom(String nom);

}
