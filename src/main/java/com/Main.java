package com;

import java.sql.SQLException;
import java.util.Scanner;

import DAO.MySqlStudentDao;
import DAO.StudentDao;
import exception.InvalidDataException;
import model.Student;

public class Main {
	static StudentDao dao = new MySqlStudentDao();
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) throws SQLException {
		System.out.println(" Student Management System ");
		boolean isContd = true;
		while (isContd) {
			printMenu();
			System.out.print("Enter your choice: ");
			String choiceInput = sc.nextLine().trim();
			int choice = Integer.parseInt(choiceInput);
			try {
				switch (choice) {
				case 1:
					addStudent();
					break;
				case 2:
					dao.viewAllStudents();
					break;
				case 3:
					updateEmail();
					break;
				case 4:
					deleteStudent();
					break;
				case 5:
					isContd = false;
					System.out.println("End");
					break;
				default:
					System.out.println("Invalid choice. Try again.");
				}
			} catch (InvalidDataException e) {
				System.out.println("[Validation Error] " + e.getMessage());
			} catch (SQLException e) {
				System.out.println("[Database Error] " + e.getMessage());
			}
		}
		sc.close();
	}

	private static void printMenu() {
		System.out.println("\n MENU ");
		System.out.println("1.Add Student");
		System.out.println("2.View All Students");
		System.out.println("3.Update Email by Mobile");
		System.out.println("4.Delete Student by ID");
		System.out.println("5.Exit");
	}

	private static void addStudent() throws InvalidDataException, SQLException {
		System.out.println("\nAdd student");

		System.out.print("Enter Name   : ");
		String name = sc.nextLine().trim();

		System.out.print("Enter Email  : ");
		String email = sc.nextLine().trim();

		System.out.print("Enter Age    : ");
		String ageInput = sc.nextLine().trim();
		if (!ageInput.matches("\\d+")) {
			throw new InvalidDataException("Age must be a positive number.");
		}
		int age = Integer.parseInt(ageInput);

		System.out.print("Enter Mobile : ");
		String mobile = sc.nextLine().trim();

		Student student = new Student(0, name, email, age, mobile);
		if (student.getName() == null || student.getName().trim().isEmpty()) {
			throw new InvalidDataException("Name must not be empty.");
		}
		if (student.getName().matches(".*\\d.*")) {
			throw new InvalidDataException("Name must not contain numeric characters.");
		}
		if (student.getEmail() == null || !student.getEmail().contains("@")) {
			throw new InvalidDataException("Email must contain '@'.");
		}
		if (student.getAge() <= 0) {
			throw new InvalidDataException("Age must be a positive number.");
		}
		if (student.getMobile() == null || !student.getMobile().matches("\\d{10}")) {
			throw new InvalidDataException("Mobile number must contain exactly 10 digits.");
		}

		dao.addStudent(student);
	}

	private static void updateEmail() throws SQLException {
		System.out.println("\n Update Email");
		System.out.print("Enter Mobile Number: ");
		String mobile = sc.nextLine().trim();
		System.out.print("Enter New Email    : ");
		String newEmail = sc.nextLine().trim();
		dao.updateEmailByMobile(mobile, newEmail);
	}

	private static void deleteStudent() throws SQLException {
		System.out.println("\n Delete Student");
		System.out.print("Enter Student ID: ");
		String idInput = sc.nextLine().trim();
		if (!idInput.matches("\\d+")) {
			System.out.println("Invalid ID. Please enter a numeric value.");
			return;
		}
		dao.deleteStudentById(Integer.parseInt(idInput));
	}

}
