package com.app.rdvservice.service;

import com.app.rdvservice.entity.Rdv;

import java.util.List;

public interface IServiceRdv {
    Rdv ajoutRdv(Rdv rdv);
    List<Rdv> getAllRdv();
    Rdv getRdvById(int id);
}
