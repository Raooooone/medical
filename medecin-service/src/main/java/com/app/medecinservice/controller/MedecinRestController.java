package com.app.medecinservice.controller;

import com.app.medecinservice.entity.Medecin;
import com.app.medecinservice.service.IServiceMedecin;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medecin/")
@AllArgsConstructor
public class MedecinRestController {

    IServiceMedecin iServiceMedecin;

    @GetMapping
    public List<Medecin> allMedecins(){
        return iServiceMedecin.getAllMedecins();
    }

    @PostMapping("add")
    public Medecin addMedecin(@RequestBody Medecin medecin){
        return iServiceMedecin.ajouterMedecin(medecin);
    }

    @GetMapping("{id}")
    public Medecin getById(@PathVariable int id) {
        return iServiceMedecin.getMedecinById(id);
    }
}
