package kz.university.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import javax.sql.DataSource;
import java.util.Arrays;
import java.util.List;

public class Launcher {
    public static void main(String[] args) {
        // 1. Загрузка контекста Spring [cite: 15]
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // 2. Создаем таблицу (специфично для H2)
        DataSource ds = (DataSource) context.getBean("dataSource");
        JdbcTemplate temp = new JdbcTemplate(ds);
        temp.execute("CREATE TABLE students (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "specialty VARCHAR(100), " +
                "age INT)");

        // 3. Получаем наш DAO [cite: 81]
        IStudentDAO dao = (IStudentDAO) context.getBean("studentDAO");

        System.out.println("--- 1. Вставка данных ---");
        dao.insert(new Student("Ivanov Ivan", "IT", 20));
        dao.insert("Petrov Petr", "Design", 22);
        dao.insertBatch(Arrays.asList(
                new Student("Sidorov", "IT", 19),
                new Student("Kim", "Economy", 21)
        ));

        System.out.println("--- 2. Список всех ---");
        for (Student s : dao.findAll()) {
            System.out.println(s);
        }

        System.out.println("\n--- 3. Поиск IT-шников ---");
        for (Student s : dao.findBySpecialty("IT")) {
            System.out.println(s);
        }

        System.out.println("\n--- 4. Обновление ---");
        Student ivan = dao.findByName("Ivan").get(0); // Находим Ивана
        dao.updateSpecialty(ivan.getId(), "CyberSecurity"); // Меняем спец
        System.out.println("Новая специальность Ивана: " + dao.findById(ivan.getId()).getSpecialty());

        System.out.println("\nВсего студентов: " + dao.countStudents());
    }
}