
package dao;

import model.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.List;

public class StudentDAOTest {

    private final StudentDAO studentDAO = new StudentDAO();

    @AfterEach
    void cleanup() throws SQLException {

        studentDAO.deleteStudent(900001);
        studentDAO.deleteStudent(900002);
        studentDAO.deleteStudent(900003);
        studentDAO.deleteStudent(900004);
    }

    @Test
    void testAddStudent() throws SQLException {

        Student student = new Student(
                900001,
                "JUnit Test",
                "junit@test.com",
                "Java",
                85.5
        );

        boolean result = studentDAO.addStudent(student);

        assertTrue(result);

        Student savedStudent = studentDAO.searchStudentById(900001);

        assertNotNull(savedStudent);
        assertEquals("JUnit Test", savedStudent.getName());
    }

    @Test
    void testGetAllStudents() throws SQLException {

        List<Student> students = studentDAO.getAllStudents();

        assertNotNull(students);
    }

    @Test
    void testSearchStudentById() throws SQLException {

        Student student = new Student(
                900001,
                "Search Test",
                "search@test.com",
                "Java",
                85.5
        );

        studentDAO.addStudent(student);

        Student savedStudent = studentDAO.searchStudentById(900001);

        assertNotNull(savedStudent);
        assertEquals(900001, savedStudent.getId());
        assertEquals("Search Test", savedStudent.getName());
    }

    @Test
void testUpdateStudent() throws SQLException {

    Student student = new Student(
           900002,
            "Update Test",
            "update@test.com",
            "Java",
            80.0
    );

    studentDAO.addStudent(student);

    Student updatedStudent = new Student(
            900002,
            "Updated Name",
            "updated@test.com",
            "Java Full Stack",
            95.0
    );

    boolean result = studentDAO.updateStudent(updatedStudent);

    assertTrue(result);

    Student savedStudent = studentDAO.searchStudentById(900002);

    assertEquals("Updated Name", savedStudent.getName());
    assertEquals("updated@test.com", savedStudent.getEmail());
    assertEquals("Java Full Stack", savedStudent.getCourse());
    assertEquals(95.0, savedStudent.getMarks());
}
@Test
void testDeleteStudent() throws SQLException {

    Student student = new Student(
            900003,
            "Delete Test",
            "delete@test.com",
            "Java",
            75.0
    );

    studentDAO.addStudent(student);

    boolean result = studentDAO.deleteStudent(900003);

    assertTrue(result);

    Student deletedStudent = studentDAO.searchStudentById(900003);

    assertNull(deletedStudent);
}
}
