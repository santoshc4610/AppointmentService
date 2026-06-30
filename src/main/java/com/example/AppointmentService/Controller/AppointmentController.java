package com.example.AppointmentService.Controller;

import com.example.AppointmentService.Dto.AppointmentRequest;
import com.example.AppointmentService.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/book")
    public ResponseEntity<?> checkAndBook(@RequestBody AppointmentRequest appointmentRequest)
    {
        return ResponseEntity.ok(appointmentService.bookAppointment(appointmentRequest));
    }

}
