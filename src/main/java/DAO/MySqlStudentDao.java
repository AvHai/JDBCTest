package DAO;

import java.sql.*;


import model.Student;

public class MySqlStudentDao implements StudentDao{
	Connection conn;
	public MySqlStudentDao() {
		try {
		this.conn = ConnectionDB.connectDB();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	public void addStudent(Student student)throws SQLException{
		String query = "INSERT INTO students (name, email, age, mobile) VALUES (?, ?, ?, ?)";
    	  PreparedStatement ps = conn.prepareStatement(query);
          ps.setString(1, student.getName());
          ps.setString(2, student.getEmail());
          ps.setInt(3, student.getAge());
          ps.setString(4, student.getMobile());
          int rows = ps.executeUpdate();
          System.out.println(rows > 0 ? "Student added to DB!" : "Failed to add student");
	}

	public void viewAllStudents()throws SQLException{
			String query = "SELECT * FROM students";
			PreparedStatement ps= conn.prepareStatement(query);
			ResultSet resultSet = ps.executeQuery();
			System.out.println("Details of Students in DB");
			if(resultSet.isBeforeFirst()) {
				while(resultSet.next()) {
					Student student = new Student(resultSet.getInt("id"),
							resultSet.getString("name"),
							resultSet.getString("email"),
							resultSet.getInt("age"),
							resultSet.getString("mobile")
	                );
	                System.out.println(student);
				}
			}
			else {
				System.out.println("No data in DB");
			}
	}

	public void updateEmailByMobile(String mobile, String newEmail) throws SQLException {
		String query = "UPDATE students SET email = ? WHERE mobile = ?";
		PreparedStatement ps = conn.prepareStatement(query);
          ps.setString(1, newEmail);
          ps.setString(2, mobile);
          int rows = ps.executeUpdate();
          System.out.println(rows > 0 ? "Email updated in DB" : "No student found with giben mobile number.");
	}

	public void deleteStudentById(int id) throws SQLException {
		String sql = "DELETE FROM students WHERE id = ?";
          PreparedStatement ps = conn.prepareStatement(sql);
          ps.setInt(1, id);
          int rows = ps.executeUpdate();
          System.out.println(rows > 0 ? "Student deleted" : "No student found with that ID");
	}

}
