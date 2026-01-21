package com.model;

public class TestRunner {

    public static void main(String[] args) {
        try {
            // 1. Create a Student Object (ID: 101, Name: Rohit, Dept: CSE)
            Student s1 = new Student();
            s1.setSid(101);
            s1.setSname("Rohit");
            s1.setSdept("CSE");

            // 2. Call the Manager to save it
            StudentManager sm = new StudentManager();
            String message = sm.insertData(s1);

            // 3. Print the result
            System.out.println(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}