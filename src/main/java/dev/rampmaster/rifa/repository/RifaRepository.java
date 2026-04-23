package dev.rampmaster.rifa.repository;

import dev.rampmaster.rifa.model.Rifa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
public interface RifaRepository extends JpaRepository<Rifa, Integer> {

}
