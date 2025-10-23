package org.example.model;

public class Student {

    long studentId;
    String name;
    String surname;
    String email;
    String department;

    public Student(long studentId, String name, String surname, String email, String department) {
        this.studentId = studentId;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.department = department;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
