package com.project.back_end.controllers;
import com.project.back_end.models.Doctor;
import com.project.back_end.services.DoctorService;
import com.project.back_end.services.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/doctors")
public class DoctorController {
    @Autowired private DoctorService doctorService;
    @Autowired private TokenService tokenService;
    @GetMapping public List<Doctor> getAllDoctors() { return doctorService.getAllDoctors(); }
    @PostMapping public Doctor addDoctor(@RequestBody Doctor doctor) { return doctorService.addDoctor(doctor); }
    @GetMapping("/{user}/{doctorId}/{date}/{token}/availability")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(@PathVariable String user, @PathVariable Long doctorId, @PathVariable String date, @PathVariable String token) {
        Map<String, Object> res = new HashMap<>();
        if (!tokenService.isValidToken(token)) {
            res.put("success", false); res.put("message", "Invalid or expired token"); res.put("user", user);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(res);
        }
        Doctor d = doctorService.getDoctorById(doctorId.intValue());
        if (d == null) { res.put("success", false); res.put("message", "Doctor not found"); return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res); }
        res.put("success", true); res.put("user", user); res.put("doctorId", doctorId); res.put("doctorName", d.getName()); res.put("date", date); res.put("availableTimes", d.getAvailableTimes());
        return ResponseEntity.ok(res);
    }
}
