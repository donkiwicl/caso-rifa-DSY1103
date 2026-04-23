package dev.rampmaster.rifa.controller;

import dev.rampmaster.rifa.DTO.RifaDTO;
import dev.rampmaster.rifa.DTO.RifaNewDTO;
import dev.rampmaster.rifa.model.Rifa;
import dev.rampmaster.rifa.service.RifaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rifas")
public class RifaController {
    @Autowired
    private RifaService rifaService;

    @GetMapping
    public ResponseEntity<List<Rifa>> getRifas() {
        return ResponseEntity.ok(rifaService.getRifas());
    }

    @PostMapping
    public ResponseEntity<RifaDTO> createRifa(@Valid @RequestBody RifaNewDTO rifa) {
        return ResponseEntity.ok(rifaService.createRifa(rifa));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rifa> getRifa(@PathVariable int id) {
        return ResponseEntity.ok(rifaService.getRifa(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rifa> updateRifa(@PathVariable int id, @Valid @RequestBody Rifa rifa) throws Exception {
        return ResponseEntity.ok(rifaService.updateRifa(id, rifa));
    }
}
