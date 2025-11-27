package kz.university.spring;

import org.springframework.jdbc.core.JdbcTemplate;
import javax.sql.DataSource;
import java.util.List;

public class StudentDAO implements IStudentDAO {
    private JdbcTemplate jdbcTemplate;

    // Сеттер для внедрения DataSource [cite: 37, 51]
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    // --- РЕАЛИЗАЦИЯ 16 МЕТОДОВ ---

    @Override
    public void insert(Student s) {
        jdbcTemplate.update("INSERT INTO students (name, specialty, age) VALUES (?, ?, ?)",
                s.getName(), s.getSpecialty(), s.getAge());
    }

    @Override
    public void insert(String name, String specialty, int age) {
        jdbcTemplate.update("INSERT INTO students (name, specialty, age) VALUES (?, ?, ?)",
                name, specialty, age);
    }

    @Override
    public void insertBatch(List<Student> students) {
        for (Student s : students) insert(s);
    }

    @Override
    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM students WHERE id = ?", id);
    }

    @Override
    public void deleteByName(String name) {
        jdbcTemplate.update("DELETE FROM students WHERE name = ?", name);
    }

    @Override
    public void deleteBySpecialty(String specialty) {
        jdbcTemplate.update("DELETE FROM students WHERE specialty = ?", specialty);
    }

    @Override
    public void deleteAll() {
        jdbcTemplate.update("DELETE FROM students");
    }

    @Override
    public void update(Student s) {
        jdbcTemplate.update("UPDATE students SET name=?, specialty=?, age=? WHERE id=?",
                s.getName(), s.getSpecialty(), s.getAge(), s.getId());
    }

    @Override
    public void updateSpecialty(int id, String newSpecialty) {
        jdbcTemplate.update("UPDATE students SET specialty=? WHERE id=?", newSpecialty, id);
    }

    @Override
    public void updateAge(int id, int newAge) {
        jdbcTemplate.update("UPDATE students SET age=? WHERE id=?", newAge, id);
    }

    @Override
    public Student findById(int id) {
        List<Student> list = jdbcTemplate.query("SELECT * FROM students WHERE id = ?",
                new Object[]{id}, new StudentRowMapper());
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM students", new StudentRowMapper());
    }

    @Override
    public List<Student> findByName(String name) {
        return jdbcTemplate.query("SELECT * FROM students WHERE name LIKE ?",
                new Object[]{"%" + name + "%"}, new StudentRowMapper());
    }

    @Override
    public List<Student> findBySpecialty(String specialty) {
        return jdbcTemplate.query("SELECT * FROM students WHERE specialty = ?",
                new Object[]{specialty}, new StudentRowMapper());
    }

    @Override
    public List<Student> findOlderThan(int age) {
        return jdbcTemplate.query("SELECT * FROM students WHERE age > ?",
                new Object[]{age}, new StudentRowMapper());
    }

    @Override
    public int countStudents() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM students", Integer.class);
    }
}