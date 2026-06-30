package com.example.AppointmentService.Dto;

import java.time.LocalDateTime;

public class AppointmentRequest {
    private String doctorName;
    private LocalDateTime appointmentTime;

    public AppointmentRequest(String doctorName, LocalDateTime appointmentTime) {
        this.doctorName = doctorName;
        this.appointmentTime = appointmentTime;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
}
