package com.example.hibernatecrud;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class StudentMain {
    public static void main(String[] args) {
        // Create
        createStudent(new Student("Ritesh", 21, "ritesh@example.com"));
        createStudent(new Student("Kabir", 22, "kabir@example.com"));

        // Read
        readStudents();

        // Update
        updateStudent(1, "Ritesh Kumar", 22, "ritesh.k@example.com");

        // Delete
        deleteStudent(2);

        // Final read to verify
        readStudents();
    }

    private static void createStudent(Student student) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(student);
        tx.commit();
        session.close();
        System.out.println("Student saved: " + student);
    }

    private static void readStudents() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Student> students = session.createQuery("from Student", Student.class).list();
        System.out.println("\nAll Students:");
        students.forEach(System.out::println);
        session.close();
    }

    private static void updateStudent(int id, String newName, int newAge, String newEmail) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Student student = session.get(Student.class, id);
        if (student != null) {
            student.setName(newName);
            student.setAge(newAge);
            student.setEmail(newEmail);
            session.update(student);
            System.out.println("Updated: " + student);
        }
        tx.commit();
        session.close();
    }

    private static void deleteStudent(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Student student = session.get(Student.class, id);
        if (student != null) {
            session.delete(student);
            System.out.println("Deleted student with ID: " + id);
        }
        tx.commit();
        session.close();
    }
}
