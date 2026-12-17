package com.student;

import com.student.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentViewer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Display all students");
            System.out.println("2. Search by roll number");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> displayAll();
                    case "2" -> {
                        System.out.print("Enter roll number: ");
                        searchByRoll(sc.nextLine().trim());
                    }
                    case "3" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void displayAll() throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student ORDER BY student_id");
             ResultSet rs = ps.executeQuery()) {
            printHeader();
            int count = 0;
            while (rs.next()) {
                printRow(rs);
                count++;
            }
            if (count == 0) System.out.println("No records found.");
            else System.out.println("Total: " + count + " student(s)");
        }
    }

    private static void searchByRoll(String rollNo) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE roll_no = ?")) {
            ps.setString(1, rollNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    printHeader();
                    printRow(rs);
                } else {
                    System.out.println("No student found with roll number " + rollNo);
                }
            }
        }
    }

    private static void printHeader() {
        System.out.printf("%-5s %-8s %-20s %-10s %-4s %-12s%n", "ID", "Roll", "Name", "Course", "Sem", "City");
        System.out.println("-------------------------------------------------------------");
    }

    private static void printRow(ResultSet rs) throws SQLException {
        System.out.printf("%-5d %-8s %-20s %-10s %-4d %-12s%n",
                rs.getInt("student_id"), rs.getString("roll_no"), rs.getString("student_name"),
                rs.getString("course"), rs.getInt("semester"), rs.getString("city"));
    }
}
