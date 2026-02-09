package lk.nsbm.studenthub.service;

import lk.nsbm.studenthub.entity.Student;
import org.springframework.data.domain.Page;

public interface StudentService {
    Student create(Student student);
    Student getById(Long id);
    Page<Student> getAll(int page, int size, String sortBy, String direction);
    Student update(Long id, Student student);
    void delete(Long id);
}
