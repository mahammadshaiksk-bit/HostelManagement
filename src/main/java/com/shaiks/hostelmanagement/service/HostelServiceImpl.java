package com.shaiks.hostelmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shaiks.hostelmanagement.model.StudentHostel;
import com.shaiks.hostelmanagement.repo.HotelRepo;

@Service
public class HostelServiceImpl implements HostelService {

	@Autowired
	HotelRepo hotelRepo;

	@Override
	public StudentHostel createStudent(StudentHostel h) {
		return hotelRepo.save(h);
	}

	@Override
	public StudentHostel getStudent(Integer id) {
		return hotelRepo.findById(id).orElseThrow();
	}

	@Override
	public List<StudentHostel> getAllStudent() {

		return hotelRepo.findAll();
	}

	@Override
	public StudentHostel updateStudent(StudentHostel studentId) {
		return hotelRepo.save(studentId);
	}

	@Override
	public void deleteStudent(Integer id) {
		hotelRepo.deleteById(id);
	}

}
