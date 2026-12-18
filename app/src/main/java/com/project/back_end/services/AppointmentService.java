package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {

    private List<Appointment> appointments = new ArrayList<>();

    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    public Appointment bookAppointment(Appointment appointment) {
        appointment.setStatus("BOOKED");
        appointments.add(appointment);
        return appointment;
    }

    public boolean cancelAppointment(int id) {
        return appointments.removeIf(a -> a.getAppointmentId() == id);
    }
}
