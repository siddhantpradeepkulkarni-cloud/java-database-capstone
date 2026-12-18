package com.project.back_end.controllers;

import com.project.back_end.models.Prescription;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private List<Prescription> prescriptions = new ArrayList<>();

    @GetMapping
    public List<Prescription> getAllPrescriptions() {
        return prescriptions;
    }

    @GetMapping("/{id}")
    public Prescription getPrescriptionById(@PathVariable int id) {
        return prescriptions.stream()
                .filter(p -> p.getPrescriptionId() == id)
                .findFirst()
                .orElse(null);
    }

    @GetMapping("/appointment/{appointmentId}")
    public Prescription getByAppointmentId(@PathVariable int appointmentId) {
        return prescriptions.stream()
                .filter(p -> p.getAppointmentId() == appointmentId)
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Prescription addPrescription(@RequestBody Prescription prescription) {
        prescriptions.add(prescription);
        return prescription;
    }

    @PutMapping("/{id}")
    public Prescription updatePrescription(@PathVariable int id, @RequestBody Prescription updated) {
        for (int i = 0; i < prescriptions.size(); i++) {
            if (prescriptions.get(i).getPrescriptionId() == id) {
                prescriptions.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deletePrescription(@PathVariable int id) {
        prescriptions.removeIf(p -> p.getPrescriptionId() == id);
        return "Prescription deleted successfully";
    }
}
