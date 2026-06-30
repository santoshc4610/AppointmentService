package com.example.AppointmentService.Dto;

import com.example.AppointmentService.Entity.AppointmentEntity;

public class AppointmentResponse {

    private AppointmentEntity appointmentEntity;
    private String appointmentStatus;

    public AppointmentResponse(AppointmentEntity appointmentEntity, String appointmentStatus)
    {
        this.appointmentEntity =appointmentEntity;
        this.appointmentStatus =appointmentStatus;
    }
    public AppointmentEntity getAppointmentEntity() {
        return appointmentEntity;
    }

    public void setAppointmentEntity(AppointmentEntity appointmentEntity) {
        this.appointmentEntity = appointmentEntity;
    }

    public String getAppointmentStatus() {
        return appointmentStatus;
    }

    public void setAppointmentStatus(String appointmentStatus) {
        this.appointmentStatus = appointmentStatus;
    }
}
