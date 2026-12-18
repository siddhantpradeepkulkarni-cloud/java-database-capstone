package com.project.back_end.services;
import com.project.back_end.models.Appointment;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class AppointmentService {
    private List<Appointment> appointments = new ArrayList<>();
    public List<Appointment> getAllAppointments() { return appointments; }
    public Appointment getAppointmentById(Long id) {
        return appointments.stream().filter(a -> a.getId() != null && a.getId().equals(id)).findFirst().orElse(null);
    }
    public Appointment bookAppointment(Appointment appointment) {
        if (appointment.getAppointmentTime() == null || appointment.getAppointmentTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment time must be in future");
        }
        if (appointment.getDoctor() == null || appointment.getPatient() == null) {
            throw new IllegalArgumentException("Doctor and Patient are required");
        }
        appointment.setStatus("BOOKED");
        appointments.add(appointment);
        return appointment;
    }
    public boolean cancelAppointment(Long id) { return appointments.removeIf(a -> a.getId() != null && a.getId().equals(id)); }
}
