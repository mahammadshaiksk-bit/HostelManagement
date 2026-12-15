package com.shaiks.hostelmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shaiks.hostelmanagement.model.StudentHostel;
import com.shaiks.hostelmanagement.service.HostelService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
//http://localhost:8080/Hostel
@RequestMapping("/Hostel")
public class HostelController {

	@Autowired
	HostelService hostelService;

	// http://localhost:8080/Hostel/getAllStudents
	@GetMapping("getAllStudents")
	List<StudentHostel> getAllStudent() {
		return hostelService.getAllStudent();
	}

	// http://localhost:8080/Hostel/create
	@PostMapping("/create")
	StudentHostel createStudent(@RequestBody StudentHostel h) {
		return hostelService.createStudent(h);
	}

	// http://localhost:8080/Hostel/getStudent/1
	@GetMapping("getStudent/{studentId}")
	StudentHostel getStudent(@PathVariable Integer studentId) {
		return hostelService.getStudent(studentId);
	}

	// http://localhost:8080/Hostel/deletedbyId/1
	@DeleteMapping("deletedbyId/{studentId}")
	String deleteStudent(@PathVariable Integer studentId) {
		hostelService.deleteStudent(studentId);
		return "Deleted Student with id " + studentId + " Successfully!";
	}

	// http://localhost:8080/Hostel/updatestudent/1
	@PutMapping("updatestudent/{id}")
	StudentHostel updatestudent(@RequestBody StudentHostel h, @PathVariable Integer id) {

		StudentHostel studentFromDB = hostelService.getStudent(id);
		studentFromDB.setCourse(h.getCourse());
		studentFromDB.setPhone(h.getPhone());
		studentFromDB.setRoomNumber(h.getRoomNumber());
		studentFromDB.setStudentName(h.getStudentName());
		studentFromDB.setYearofJoining(h.getYearofJoining());
		return hostelService.updateStudent(studentFromDB);
	}

}