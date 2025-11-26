package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Entity.Doctor;
import com.example.Service.DoctorService;

@RestController
public class DoctorController {

	@Autowired
	DoctorService ds;
	@PostMapping("doctor")
	String addDoctor(@RequestBody Doctor d) {
		
		ds.addDoctor(d);
		return "Doctor is added";
	}
	@DeleteMapping("doctor/{id}")
	String deleteDoctor(@PathVariable int id) {
		
		ds.deleteDoctor(id);
		return "Doctor is deleted";
	}
	@GetMapping("doctor/{id}")
	 public Doctor getdoctor(@PathVariable int id) {
		
		Doctor d= ds.getDoctor(id);
		return d;
	}
}
