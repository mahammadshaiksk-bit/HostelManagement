package com.shaiks.hostelmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shaiks.hostelmanagement.model.StudentHostel;

@Service
public interface HostelService {

	StudentHostel createStudent(StudentHostel h);

	StudentHostel getStudent(Integer id);

	List<StudentHostel> getAllStudent();

	StudentHostel updateStudent(StudentHostel id);

	void deleteStudent(Integer id);

}
