package com.project.back_end.controllers;
import com.project.back_end.models.Prescription;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
@RestController @RequestMapping("/api/prescriptions")
public class PrescriptionController {
    private List<Prescription> list = new ArrayList<>();
    @GetMapping public List<Prescription> getAll() { return list; }
    @GetMapping("/{id}") public ResponseEntity<Prescription> getById(@PathVariable Long id) {
        return list.stream().filter(p -> p.getPrescriptionId().equals(id)).findFirst().map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/appointment/{appointmentId}") public ResponseEntity<Prescription> getByAppointment(@PathVariable Long appointmentId) {
        return list.stream().filter(p -> p.getAppointmentId().equals(appointmentId)).findFirst().map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PostMapping public Prescription add(@RequestBody Prescription p) { list.add(p); return p; }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { list.removeIf(p -> p.getPrescriptionId().equals(id)); return "Deleted"; }
}
