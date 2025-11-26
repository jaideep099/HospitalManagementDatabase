package com.example.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Entity.Appointment;
import com.example.Repository.AppointmentRepo;

@Service
public class AppointmentServiceImpl implements AppointmentService {

	
	@Autowired
	AppointmentRepo ar;
	
	@Override
	public void saveAppointment(Appointment a) {
		
		ar.save(a);
		
	}

	@Override
	public void deleteAppointment(int id) {
		ar.deleteById(id);
		
	}

	@Override
	public Appointment getAppointment(int id) {
		
		Optional<Appointment> o = ar.findById(id);
		Appointment a= o.get();
		return a;
	}

}
