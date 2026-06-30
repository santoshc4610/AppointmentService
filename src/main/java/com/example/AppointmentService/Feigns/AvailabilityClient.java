package com.example.AppointmentService.Feigns;

import com.example.AvailabilityService.Entity.Slots;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@FeignClient(name ="AvailabilityClient",url = "${services.availability-url}")
public interface AvailabilityClient {

    @PostMapping("/availability/checkAndBook")
    Slots checkAndBook(@RequestBody LocalDateTime appointmentTime);

}
