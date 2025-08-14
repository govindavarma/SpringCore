package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.model.Appointment;

public class AppointmentService {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        Appointment appointment = (Appointment) context.getBean("appointment");

        String result = appointment.book("DOC101", "2025-04-10");
        System.out.println(result); // should print "Appointment confirmed"

        String result2 = appointment.book("DOC101", "2025-04-11");
        System.out.println(result2); // should print "Doctor not available"
    }
}
