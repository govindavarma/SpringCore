package com.model;

import java.time.LocalDate;
import java.util.*;

public class Doctor{

    private Map<String, List<LocalDate>> doctorSchedule = new HashMap<>();

    public Doctor() {
        // Sample data: DOC101 is available on April 10, 2025
        List<LocalDate> doc101Dates = new ArrayList<>();
        doc101Dates.add(LocalDate.of(2025, 4, 10));
        doc101Dates.add(LocalDate.of(2025, 4, 15));

        doctorSchedule.put("DOC101", doc101Dates);

        List<LocalDate> doc102Dates = new ArrayList<>();
        doc102Dates.add(LocalDate.of(2025, 4, 12));

        doctorSchedule.put("DOC102", doc102Dates);
    }

    public boolean isDoctorAvailable(String doctorId, LocalDate date) {
        List<LocalDate> dates = doctorSchedule.get(doctorId);
        return dates != null && dates.contains(date);
    }
}
