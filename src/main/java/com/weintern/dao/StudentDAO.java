package com.weintern.dao;



import com.weintern.database.DatabaseConnection;
import com.weintern.model.Student;

import java.sql.*;

public class StudentDAO {

    public void createTable() {

        String sql = """
                CREATE TABLE IF NOT EXISTS students(
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100),
                department VARCHAR(100),
                marks DOUBLE
                )
                """;

        try(Connection con = DatabaseConnection.getConnection();
            Statement stmt = con.createStatement()) {

            stmt.execute(sql);

            System.out.println("Table created.");

        } catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void insertRecord(Student student){

        String sql =
                "INSERT INTO students(name,department,marks) VALUES(?,?,?)";

        try(Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,student.getName());
            ps.setString(2,student.getDepartment());
            ps.setDouble(3,student.getMarks());

            ps.executeUpdate();

            System.out.println("Inserted Successfully");

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void getAllRecords(){

        String sql="SELECT * FROM students";

        try(Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next()){

                System.out.println("----------------");

                System.out.println("ID : "+rs.getInt("id"));
                System.out.println("Name : "+rs.getString("name"));
                System.out.println("Department : "+rs.getString("department"));
                System.out.println("Marks : "+rs.getDouble("marks"));

            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void updateRecord(int id,double marks){

        String sql=
                "UPDATE students SET marks=? WHERE id=?";

        try(Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setDouble(1,marks);
            ps.setInt(2,id);

            int rows=ps.executeUpdate();

            System.out.println(rows+" row updated");

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void deleteRecord(int id){

        String sql=
                "DELETE FROM students WHERE id=?";

        try(Connection con=DatabaseConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            int rows=ps.executeUpdate();

            System.out.println(rows+" row deleted");

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

}
