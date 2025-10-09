package service;

import dao.StudentDao;
import model.Student;

import java.util.List;

public class StudentService {
    private StudentDao studentDao = new StudentDao();

    public void createStudent(Student student) {
        studentDao.createStudent(student);
    }

    public void updateStudent(Student student) {
        studentDao.updateStudent(student);
    }

    public void deleteStudentById(int id) {
        studentDao.deleteStudentById(id);
    }

    public void deleteAllStudents() {
        studentDao.deleteAllStudents();
    }

    public Student getStudentById(int id) {
        return studentDao.getStudentById(id);
    }

    public Student getStudentByName(String name) {
        return studentDao.getStudentByName(name);
    }

    public Student getStudentByEmail(String email) {
        return studentDao.getStudentByEmail(email);
    }

    public Student getStudentByPhone(String phone) {
        return studentDao.getStudentByPhone(phone);
    }

    public List<Student> getAllStudents() {
        return studentDao.getAllStudents();
    }
}