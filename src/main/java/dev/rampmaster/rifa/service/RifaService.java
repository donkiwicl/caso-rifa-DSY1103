package dev.rampmaster.rifa.service;

import dev.rampmaster.rifa.DTO.RifaDTO;
import dev.rampmaster.rifa.DTO.RifaNewDTO;
import dev.rampmaster.rifa.model.Rifa;
import dev.rampmaster.rifa.repository.RifaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RifaService {
    @Autowired
    private RifaRepository rifaRepository;

    public List<Rifa> getRifas() {
        return rifaRepository.findAll();
    }

    public Rifa getRifa(int id) {
        return rifaRepository.findById(id).get();
    }

    public RifaDTO createRifa(RifaNewDTO newRifaDTO) {
        Rifa rifa = new Rifa(0, newRifaDTO.getName(), newRifaDTO.getDescription(), new Date(), true);
        rifa = rifaRepository.save(rifa);
        RifaDTO rifaDTO = new RifaDTO(rifa.getId(), rifa.getName(), rifa.getDescription());
        return rifaDTO;
    }

    public Rifa updateRifa(int id, Rifa rifa) throws Exception {

        Rifa checkRifa = rifaRepository.findById(id).get();
        if ( checkRifa.getId() != id) {
            throw new Exception("Solicitud Invalida");
        }

        return rifaRepository.save(rifa);
    }

    public void deleteRifa(int id) {
        Rifa rifa = rifaRepository.findById(id).get();
        rifaRepository.delete(rifa);
    }
}
