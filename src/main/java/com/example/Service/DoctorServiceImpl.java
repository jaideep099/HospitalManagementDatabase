package com.example.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Entity.Doctor;
import com.example.Repository.DoctorRepo;

@Service
public class DoctorServiceImpl implements DoctorService{

	@Autowired
	DoctorRepo dr;
	
	@Override
	public void addDoctor(Doctor d) {

                dr.save(d);
		
	}

	@Override
	public void deleteDoctor(int id) {
		
		dr.deleteById(id);
	}

	@Override
	public Doctor getDoctor(int id) {
		
		Optional<Doctor> o= dr.findById(id);
		Doctor d = o.get();
		return d;
	}

	
}
