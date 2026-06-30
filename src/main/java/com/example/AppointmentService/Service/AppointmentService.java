package com.example.AppointmentService.Service;

import com.example.AppointmentService.Dto.AppointmentRequest;
import com.example.AppointmentService.Dto.AppointmentResponse;
import com.example.AppointmentService.Entity.AppointmentEntity;
import com.example.AppointmentService.Exceptions.NoSlotsFoundException;
import com.example.AppointmentService.Feigns.AvailabilityClient;
import com.example.AppointmentService.Repository.AppointmentRepository;
import com.example.AvailabilityService.Entity.Slots;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AvailabilityClient availabilityClient;

    public AppointmentService(AppointmentRepository appointmentRepository,AvailabilityClient availabilityClient)
    {
        this.appointmentRepository = appointmentRepository;
        this.availabilityClient = availabilityClient;
    }

    public AppointmentResponse bookAppointment(AppointmentRequest appointmentRequest)
    {

        try {
            Slots slot = availabilityClient.checkAndBook(appointmentRequest.getAppointmentTime());
            AppointmentEntity appointmentEntity = new AppointmentEntity(UUID.randomUUID(),slot,appointmentRequest.getDoctorName());
            return appointmentRepository.save(appointmentEntity);
        }
        catch(FeignException.NotFound ex)
        {
            throw new NoSlotsFoundException("No Available Slots");
        }
    }
}
