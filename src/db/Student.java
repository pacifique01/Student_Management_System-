package db;

import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import database.DatabaseOperations; // Import your interface
import model.Person;               // Import your abstract class

// 1. Extend Person and implement the interface
public class Student extends Person implements DatabaseOperations {
    private int id;
    private String gender; // Gender stays here as it's not in Person
    private String course;
    private double marks;

    public Student(int id, String name, String email, String gender, String course, double marks) {
        // 2. Call the parent (Person) constructor
        super(name, email);
        this.id = id;
        this.gender = gender;
        this.course = course;
        this.marks = marks;
    }

    // 3. Requirement: Override displayInfo
    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + id + " | Name: " + name + " | Course: " + course);
    }

    // 4. Implement Interface Methods (Mapped to your DB logic)
    @Override
    public void add() {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "INSERT INTO students (id, name, email, gender, course, marks) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, gender);
            ps.setString(5, course);
            ps.setDouble(6, marks);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Add Error: " + e.getMessage());
        }
    }

    // These satisfy the interface requirements
    @Override public void delete() { delete(this.id); }
    @Override public void update() { update(this.id, this.name, this.email, this.gender, this.course, this.marks); }
    @Override public void search(String keyword) { /* Logic for keyword search if needed */ }

    // --- KEEP YOUR EXISTING STATIC METHODS BELOW SO dashboard2.java DOESN'T BREAK ---

    public static void update(int id, String name, String email, String gender, String course, double marks) {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "UPDATE students SET name=?, email=?, gender=?, course=?, marks=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, gender);
            ps.setString(4, course);
            ps.setDouble(5, marks);
            ps.setInt(6, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    public static void delete(int id) {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    public static void search(JTable table, int id) {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "SELECT id, name, email, gender, course, marks FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Object[] row = {rs.getInt("id"), rs.getString("name"), rs.getString("email"), 
                                rs.getString("gender"), rs.getString("course"), rs.getDouble("marks")};
                model.addRow(row);
            }
        } catch (Exception e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    public static void loadTable(JTable table) {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "SELECT id, name, email, gender, course, marks FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Object[] row = {rs.getInt("id"), rs.getString("name"), rs.getString("email"), 
                                rs.getString("gender"), rs.getString("course"), rs.getDouble("marks")};
                model.addRow(row);
            }
        } catch (Exception e) {
            System.out.println("Load Table Error: " + e.getMessage());
        }
    }

    public static void loadTableSorted(JTable table, String criteria) {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "SELECT id, name, email, gender, course, marks FROM students ORDER BY " + criteria + " ASC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Object[] row = {rs.getInt("id"), rs.getString("name"), rs.getString("email"), 
                                rs.getString("gender"), rs.getString("course"), rs.getDouble("marks")};
                model.addRow(row);
            }
        } catch (Exception e) {
            System.out.println("Sort Error: " + e.getMessage());
        }
    }

    public static void filterGender(JTable table, String gender) {
        try {
            Connection con = MyConnection.getConnection();
            String sql = "SELECT id, name, email, gender, course, marks FROM students WHERE gender=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gender);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                Object[] row = {rs.getInt("id"), rs.getString("name"), rs.getString("email"), 
                                rs.getString("gender"), rs.getString("course"), rs.getDouble("marks")};
                model.addRow(row);
            }
        } catch (Exception e) {
            System.out.println("Filter Error: " + e.getMessage());
        }
    }
}