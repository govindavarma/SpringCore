package com.model;

import java.time.LocalDate;

public class Appointment {

    private Doctor doctor;

    public Appointment() {
    }

    public void setDoctorRepository(Doctor doctor) {
        this.doctor = doctor;
    }

    public String book(String doctorId, String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        boolean available = doctor.isDoctorAvailable(doctorId, date);
        return available ? "Appointment confirmed" : "Doctor not available";
    }
}
