package DAO;

import java.sql.SQLException;

import model.Student;

public interface StudentDao {
	    void addStudent(Student student) throws SQLException;
	    void viewAllStudents() throws SQLException;
	    void updateEmailByMobile(String mobile, String newEmail) throws SQLException;
	    void deleteStudentById(int id) throws SQLException;
	}

