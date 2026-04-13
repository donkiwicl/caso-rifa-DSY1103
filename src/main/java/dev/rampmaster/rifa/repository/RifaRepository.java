package dev.rampmaster.rifa.repository;

import dev.rampmaster.rifa.model.Rifa;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
public class RifaRepository {
    private List<Rifa> rifaList = new ArrayList<>();

    public RifaRepository() {
        rifaList.add(new Rifa(1,"Rifa Base","Descripcion Prueba", null,true));
    }

    // Create
    public Rifa createRifa(Rifa rifa) {
        rifaList.add(rifa);
        return rifa;
    }

    // Read
    public List<Rifa> getRifas() {
        return rifaList;
    }

    public Rifa getRifa(int id) {
        for (Rifa rifa : rifaList) {
            if (rifa.getId() == id) {
                return rifa;
            }
        }
        return null;
    }

    public Rifa getRifaByName(String name) {
        for (Rifa rifa : rifaList) {
            if (rifa.getName().equals(name)) {
                return rifa;
            }
        }
        return null;
    }

    // Update
    public Rifa updateRifa(Rifa rifa) {
        int rifaPosition = 0;
        Rifa currentRifa = null;
        for (int i = 0; i < rifaList.size(); i++) {
            if (rifaList.get(i).getId() == rifa.getId()) {
                rifaPosition = i;
                currentRifa = rifaList.get(rifaPosition);
                break;
            }
        }
        if (currentRifa == null) {
            return null;
        }
        currentRifa.setName(rifa.getName());
        currentRifa.setDescription(rifa.getDescription());
        currentRifa.setActive(rifa.isActive());

        rifaList.set(rifaPosition, currentRifa);

        return currentRifa;
    }

    // Delete
    public void deleteRifa(int id) {
        Rifa rifa = getRifa(id);
        rifaList.remove(rifa);
    }
}
