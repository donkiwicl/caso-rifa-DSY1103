package dev.rampmaster.rifa.service;

import dev.rampmaster.rifa.model.Rifa;
import dev.rampmaster.rifa.repository.RifaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RifaService {
    @Autowired
    private RifaRepository rifaRepository;

    public List<Rifa> getRifas() {
        return rifaRepository.getRifas();
    }

    public Rifa getRifa(int id) {
        return rifaRepository.getRifa(id);
    }

    public Rifa createRifa(Rifa rifa) {
        return rifaRepository.createRifa(rifa);
    }

    public Rifa updateRifa(int id, Rifa rifa) throws Exception {

        Rifa checkRifa = rifaRepository.getRifa(id);
        if (checkRifa == null || checkRifa.getId() != id) {
            throw new Exception("Solicitud Invalida");
        }

        return rifaRepository.updateRifa(rifa);
    }

    public void deleteRifa(int id) {
        rifaRepository.deleteRifa(id);
    }
}
