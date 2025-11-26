package com.example.Service;

import com.example.Entity.Appointment;

public interface AppointmentService {

	void saveAppointment(Appointment a);
	void deleteAppointment(int id);
	public Appointment getAppointment(int id);
}
