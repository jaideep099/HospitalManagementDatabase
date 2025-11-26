package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entity.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Integer> {

}
