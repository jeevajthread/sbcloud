package com.jthread.sbdemo.service;

import com.jthread.sbdemo.entity.Student;
import com.jthread.sbdemo.exception.ResourceNotFoundException;
import com.jthread.sbdemo.repository.StudentRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student student(long id, String name, int age) {
        Student s = new Student();
        // assuming setters exist; adjust if you use builder/constructor
        s.setId(id);
        s.setName(name);
        s.setAge(age);
        return s;
    }

    @Test
    @DisplayName("saveStudent delegates to repository.save and returns saved entity")
    void saveStudent_success() {
        Student input = student(0L, "Alice", 20);
        Student saved = student(1L, "Alice", 20);
        when(studentRepository.save(input)).thenReturn(saved);

        Student result = studentService.saveStudent(input);

        assertThat(result).isEqualTo(saved);
        verify(studentRepository).save(input);
    }

    @Test
    @DisplayName("listStudent returns all students")
    void listStudent_success() {
        List<Student> data = Arrays.asList(student(1L, "A", 18), student(2L, "B", 19));
        when(studentRepository.findAll()).thenReturn(data);

        List<Student> result = studentService.listStudent();

        assertThat(result).containsExactlyElementsOf(data);
        verify(studentRepository).findAll();
    }

    @Test
    @DisplayName("getStudentsPage(page,size) delegates to repository with plain PageRequest")
    void getStudentsPage_basic() {
        int page = 1, size = 5;
        Page<Student> pageData =
                new PageImpl<>(List.of(student(1L, "A", 18)), PageRequest.of(page, size), 1);
        when(studentRepository.findAll(PageRequest.of(page, size))).thenReturn(pageData);

        Page<Student> result = studentService.getStudentsPage(page, size);

        assertThat(result.getContent()).hasSize(1);
        verify(studentRepository).findAll(PageRequest.of(page, size));
    }

    @Test
    @DisplayName("getStudentsPage(page,size,sortBy,asc) uses ascending sort")
    void getStudentsPage_sortedAsc() {
        int page = 0, size = 10;
        String sortBy = "name", sortDir = "asc";
        Sort sort = Sort.by(sortBy).ascending();
        PageRequest pr = PageRequest.of(page, size, sort);

        Page<Student> pageData =
                new PageImpl<>(List.of(student(1L, "Adam", 21)), pr, 1);

        when(studentRepository.findAll(pr)).thenReturn(pageData);

        Page<Student> result = studentService.getStudentsPage(page, size, sortBy, sortDir);

        assertThat(result.getContent()).extracting(Student::getName).containsExactly("Adam");
        verify(studentRepository).findAll(pr);
    }

    @Test
    @DisplayName("getStudentsPage(page,size,sortBy,desc) uses descending sort")
    void getStudentsPage_sortedDesc() {
        int page = 0, size = 10;
        String sortBy = "age", sortDir = "desc";
        Sort sort = Sort.by(sortBy).descending();
        PageRequest pr = PageRequest.of(page, size, sort);

        Page<Student> pageData =
                new PageImpl<>(List.of(student(2L, "Bob", 23)), pr, 1);

        when(studentRepository.findAll(pr)).thenReturn(pageData);

        Page<Student> result = studentService.getStudentsPage(page, size, sortBy, sortDir);

        assertThat(result.getContent()).extracting(Student::getAge).containsExactly(23);
        verify(studentRepository).findAll(pr);
    }

    @Nested
    class GetStudentById {

        @Test
        @DisplayName("getStudentById returns student when found")
        void getStudentById_found() {
            Student s = student(42L, "Zed", 30);
            when(studentRepository.findById(42L)).thenReturn(Optional.of(s));

            Student result = studentService.getStudentById(42L);

            assertThat(result).isEqualTo(s);
            verify(studentRepository).findById(42L);
        }

        @Test
        @DisplayName("getStudentById throws when not found")
        void getStudentById_notFound() {
            when(studentRepository.findById(99L)).thenReturn(Optional.empty());

            assertThrows(ResourceNotFoundException.class,
                    () -> studentService.getStudentById(99L));

            verify(studentRepository).findById(99L);
        }
    }

    @Nested
    class UpdateStudent {

        @Test
        @DisplayName("updateStudent updates name and age and saves")
        void updateStudent_success() {
            Student existing = student(10L, "Old", 18);
            Student input    = student(10L, "New", 21);
            Student saved    = student(10L, "New", 21);

            when(studentRepository.findById(10L)).thenReturn(Optional.of(existing));
            when(studentRepository.save(any(Student.class))).thenReturn(saved);

            Student result = studentService.updateStudent(10L, input);

            assertThat(result.getName()).isEqualTo("New");
            assertThat(result.getAge()).isEqualTo(21);

            // capture to ensure fields were set before save
            ArgumentCaptor<Student> captor = ArgumentCaptor.forClass(Student.class);
            verify(studentRepository).save(captor.capture());
            Student toSave = captor.getValue();
            assertThat(toSave.getId()).isEqualTo(10L);
            assertThat(toSave.getName()).isEqualTo("New");
            assertThat(toSave.getAge()).isEqualTo(21);
        }

        @Test
        @DisplayName("updateStudent throws when id not found")
        void updateStudent_notFound() {
            when(studentRepository.findById(777L)).thenReturn(Optional.empty());

            assertThrows(ResourceNotFoundException.class,
                    () -> studentService.updateStudent(777L, student(777L, "X", 1)));

            verify(studentRepository).findById(777L);
            verify(studentRepository, never()).save(any());
        }
    }

    @Nested
    class DeleteStudent {

        @Test
        @DisplayName("deleteStudent deletes when found")
        void deleteStudent_success() {
            when(studentRepository.findById(5L)).thenReturn(Optional.of(student(5L, "K", 10)));

            studentService.deleteStudent(5L);

            verify(studentRepository).findById(5L);
            verify(studentRepository).deleteById(5L);
        }

        @Test
        @DisplayName("deleteStudent throws when not found")
        void deleteStudent_notFound() {
            when(studentRepository.findById(404L)).thenReturn(Optional.empty());

            assertThrows(ResourceNotFoundException.class,
                    () -> studentService.deleteStudent(404L));

            verify(studentRepository).findById(404L);
            verify(studentRepository, never()).deleteById(anyLong());
        }
    }

    @Test
    @DisplayName("getStudentByName delegates to repository")
    void getStudentByName_success() {
        List<Student> expected = List.of(student(1L, "Ana", 20));
        when(studentRepository.findByName("Ana")).thenReturn(expected);

        List<Student> result = studentService.getStudentByName("Ana");

        assertThat(result).isEqualTo(expected);
        verify(studentRepository).findByName("Ana");
    }

    @Test
    @DisplayName("getStudentByNameAndAge delegates to repository")
    void getStudentByNameAndAge_success() {
        Student expected = student(2L, "Bob", 22);
        when(studentRepository.findByNameAndAge("Bob", 22)).thenReturn(expected);

        Student result = studentService.getStudentByNameAndAge("Bob", 22);

        assertThat(result).isEqualTo(expected);
        verify(studentRepository).findByNameAndAge("Bob", 22);
    }
}
