package com.weintern;

import com.weintern.dao.StudentDAO;
import com.weintern.model.Student;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.createTable();

        dao.insertRecord(
                new Student("John","Computer Science",90)
        );

        dao.insertRecord(
                new Student("Alice","IT",95)
        );

        System.out.println("\nAll Students");

        dao.getAllRecords();

        dao.updateRecord(1,99);

        System.out.println("\nAfter Update");

        dao.getAllRecords();

        dao.deleteRecord(2);

        System.out.println("\nAfter Delete");

        dao.getAllRecords();

    }

}