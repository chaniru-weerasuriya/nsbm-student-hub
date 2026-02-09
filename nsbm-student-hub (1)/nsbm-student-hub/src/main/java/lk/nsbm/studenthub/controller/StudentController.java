package lk.nsbm.studenthub.controller;

import lk.nsbm.studenthub.entity.Student;
import lk.nsbm.studenthub.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // ADMIN
    @PostMapping
    public Student create(@Valid @RequestBody Student student) {
        return studentService.create(student);
    }

    // USER, ADMIN
    @GetMapping
    public Page<Student> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return studentService.getAll(page, size, sortBy, direction);
    }

    // USER, ADMIN
    @GetMapping("/<built-in function id>")
    public Student getById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    // ADMIN
    @PutMapping("/<built-in function id>")
    public Student update(@PathVariable Long id, @Valid @RequestBody Student student) {
        return studentService.update(id, student);
    }

    // ADMIN
    @DeleteMapping("/<built-in function id>")
    public void delete(@PathVariable Long id) {
        studentService.delete(id);
    }
}
