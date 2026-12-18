package com.project.back_end.services;
import com.project.back_end.models.Doctor;
import com.project.back_end.models.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.*;
@Service
public class DoctorService {
    private List<Doctor> doctors = new ArrayList<>();
    @Autowired private TokenService tokenService;
    public List<Doctor> getAllDoctors() { return doctors; }
    public Doctor getDoctorById(int id) { return doctors.stream().filter(d -> d.getId() != null && d.getId() == id).findFirst().orElse(null); }
    public Doctor addDoctor(Doctor doctor) { doctors.add(doctor); return doctor; }
    public boolean deleteDoctor(int id) { return doctors.removeIf(d -> d.getId() != null && d.getId() == id); }
    public List<String> getAvailableTimes(Long doctorId, LocalDate date) {
        Doctor d = getDoctorById(doctorId.intValue());
        if (d == null || d.getAvailableTimes() == null) return new ArrayList<>();
        return d.getAvailableTimes();
    }
    public ResponseEntity<Map<String, String>> validateDoctorLogin(Login login) {
        Map<String, String> res = new HashMap<>();
        if (login == null || login.getEmail() == null || login.getPassword() == null) {
            res.put("message", "Email and password required"); res.put("error", "Missing credentials");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }
        Doctor found = doctors.stream().filter(d -> login.getEmail().equals(d.getEmail())).findFirst().orElse(null);
        if (found == null || !found.getPassword().equals(login.getPassword())) {
            res.put("message", "Invalid email or password"); res.put("error", "Unauthorized");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(res);
        }
        res.put("message", "Login successful"); res.put("token", tokenService.generateToken(found.getEmail())); res.put("doctorId", String.valueOf(found.getId()));
        return ResponseEntity.ok(res);
    }
}
