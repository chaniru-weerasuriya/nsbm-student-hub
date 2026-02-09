package lk.nsbm.studenthub.service.impl;

import lk.nsbm.studenthub.entity.Student;
import lk.nsbm.studenthub.exception.NotFoundException;
import lk.nsbm.studenthub.repository.StudentRepository;
import lk.nsbm.studenthub.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public Student create(Student student) {
        // rely on DB unique constraint, but quick check helps UX
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new DataIntegrityViolationException("Email already exists");
        }
        return studentRepository.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public Student getById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Student> getAll(int page, int size, String sortBy, String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return studentRepository.findAll(pageable);
    }

    @Override
    public Student update(Long id, Student student) {
        Student existing = getById(id);

        // If changing email, ensure uniqueness
        if (!existing.getEmail().equalsIgnoreCase(student.getEmail())
                && studentRepository.existsByEmail(student.getEmail())) {
            throw new DataIntegrityViolationException("Email already exists");
        }

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setBatch(student.getBatch());
        existing.setGpa(student.getGpa());

        return studentRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Student existing = getById(id);
        studentRepository.delete(existing);
    }
}
