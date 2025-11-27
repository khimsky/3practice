package kz.university.spring;
import java.util.List;

public interface IStudentDAO {
    // --- Группа 1: Добавление (3 метода) ---
    void insert(Student student);
    void insert(String name, String specialty, int age);
    void insertBatch(List<Student> students);

    // --- Группа 2: Удаление (4 метода) ---
    void deleteById(int id);
    void deleteByName(String name);
    void deleteBySpecialty(String specialty);
    void deleteAll();

    // --- Группа 3: Обновление (3 метода) ---
    void update(Student student);
    void updateSpecialty(int id, String newSpecialty);
    void updateAge(int id, int newAge);

    // --- Группа 4: Поиск и статистика (6 методов) ---
    Student findById(int id);
    List<Student> findAll();
    List<Student> findByName(String name);
    List<Student> findBySpecialty(String specialty);
    List<Student> findOlderThan(int age);
    int countStudents();
}