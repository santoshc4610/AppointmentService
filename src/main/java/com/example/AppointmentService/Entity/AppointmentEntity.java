package com.example.AppointmentService.Entity;


import com.example.AvailabilityService.Entity.Slots;

import java.util.UUID;

public class AppointmentEntity {

    private UUID appointmentID;
    private Slots slotInfo;
    private String doctorName;

    public AppointmentEntity(UUID appointmentID,Slots slotInfo, String doctorName)
    {
        this.appointmentID =appointmentID;
        this.slotInfo = slotInfo;
        this.doctorName =doctorName;
    }

    public UUID getAppointmentID() {
        return appointmentID;
    }

    public void setAppointmentID(UUID appointmentID) {
        this.appointmentID = appointmentID;
    }

    public Slots getSlotInfo() {
        return slotInfo;
    }

    public void setSlotInfo(Slots slotInfo) {
        this.slotInfo = slotInfo;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }
}
