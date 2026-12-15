package com.shaiks.hostelmanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "StudentHostel")
@Setter
@Getter
public class StudentHostel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer studentId;

	String studentName;
	String phone;
	String course;
	Integer yearofJoining;
	int roomNumber;

	public Integer getStudentId() {
		return studentId;
	}

	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public Integer getYearofJoining() {
		return yearofJoining;
	}

	public void setYearofJoining(Integer yearofJoining) {
		this.yearofJoining = yearofJoining;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

}
