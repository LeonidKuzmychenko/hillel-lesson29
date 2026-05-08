package lk.tech;

import lk.tech.config.DataBaseConfig;
import lk.tech.model.TeacherEntity;
import lk.tech.services.TeacherService;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

public class DatabaseMetadataExample {

    public static void main(String[] args) {
        try (Connection connection = DataBaseConfig.getConnection()) {

            TeacherService service = new TeacherService(connection);
            System.out.println(service.findAll().size());

            TeacherEntity newTeacher = TeacherEntity.builder()
                    .name("Дмитро")
                    .birthDate(LocalDate.parse("1991-01-01"))
                    .employmentStartDate(LocalDate.now())
                    .build();

            Optional<TeacherEntity> savedTeacherOptional = service.save(newTeacher);

            System.out.println(service.findAll().size());

            if (savedTeacherOptional.isPresent()) {
                TeacherEntity teacherEntity = savedTeacherOptional.get();
                Long id = teacherEntity.getId();
                service.delete(id);
                System.out.println(service.findAll().size());
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}