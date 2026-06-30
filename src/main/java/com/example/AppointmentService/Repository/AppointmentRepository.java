package com.example.AppointmentService.Repository;

import com.example.AppointmentService.Dto.AppointmentResponse;
import com.example.AppointmentService.Entity.AppointmentEntity;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class AppointmentRepository {

    private final Map<UUID,AppointmentEntity> AppointmentRepo= new ConcurrentHashMap<>();

    public AppointmentResponse save(AppointmentEntity appointmentEntity)
    {
        AppointmentRepo.put(appointmentEntity.getAppointmentID(),appointmentEntity);
        return new AppointmentResponse(appointmentEntity,"Success");
    }

    public AppointmentEntity getAppointmentInfo(UUID appointmentId)
    {
        return AppointmentRepo.get(appointmentId);
    }

    public boolean cancel(UUID appointmentID)
    {
        AppointmentRepo.remove(appointmentID);
        return true;
    }
}
