package com.shaiks.hostelmanagement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shaiks.hostelmanagement.model.StudentHostel;

@Repository
public interface HotelRepo extends JpaRepository<StudentHostel, Integer> {

}
