package kz.university.spring;

public class Student {
    private int id;
    private String name;
    private String specialty;
    private int age;

    public Student() {}

    public Student(String name, String specialty, int age) {
        this.name = name;
        this.specialty = specialty;
        this.age = age;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | Спец: %s | Возраст: %d", id, name, specialty, age);
    }
}