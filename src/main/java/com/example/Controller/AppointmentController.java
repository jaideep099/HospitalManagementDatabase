package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Appointment;
import com.example.Service.AppointmentService;

@RestController
public class AppointmentController {

	@Autowired
	AppointmentService as;
	
	
	@PostMapping("appointment")
	String addAppointment(@RequestBody Appointment a) {
		
		as.saveAppointment(a);
		return "Appointment is added";
	}
	@DeleteMapping("appointment/{id}")
	String deleteAppointment(@PathVariable int id) {
		
		as.deleteAppointment(id);
		return "Appointment is deleted";
	}
	@GetMapping("appointment/{id}")
	Appointment getAppointment(@PathVariable int id) {
		
		Appointment a= as.getAppointment(id);
		return a;
		
		
	}
}
