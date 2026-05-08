package lk.tech.repositories;

import lk.tech.model.TeacherEntity;
import lombok.RequiredArgsConstructor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class TeacherRepository {

    private final Connection connection;

    public List<TeacherEntity> findAll() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT * FROM school.teacher");
        List<TeacherEntity> teacherEntities = new ArrayList<>();
        while (resultSet.next()) {
            TeacherEntity teacher = TeacherEntity.builder()
                    .id(resultSet.getLong("id"))
                    .name(resultSet.getString("name"))
                    .birthDate(resultSet.getDate("birth_date").toLocalDate())
                    .employmentStartDate(resultSet.getDate("employment_start_date").toLocalDate())
                    .build();
            teacherEntities.add(teacher);
        }
        return teacherEntities;
    }

    public TeacherEntity findOne(Long id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    /**
     *
     * @param teacher без id створюється новий запис в базі, з id змінюється існуючий
     * @return
     * @throws SQLException
     */
    public Optional<TeacherEntity> save(TeacherEntity teacher) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement(""" 
                INSERT INTO school.teacher (name, birth_date, employment_start_date)
                VALUES (?, ?, ?)
                returning *
        """);
        preparedStatement.setString(1, teacher.getName());
        preparedStatement.setDate(2, Date.valueOf(teacher.getBirthDate()));
        preparedStatement.setDate(3, Date.valueOf(teacher.getEmploymentStartDate()));
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            TeacherEntity savedTeacher = TeacherEntity.builder()
                    .id(resultSet.getLong("id"))
                    .name(resultSet.getString("name"))
                    .birthDate(resultSet.getDate("birth_date").toLocalDate())
                    .employmentStartDate(resultSet.getDate("employment_start_date").toLocalDate())
                    .build();
            return Optional.of(savedTeacher);
        }
        return Optional.empty();
    }

    public void delete(Long id) throws SQLException {
        PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM school.teacher WHERE id = ?");
        preparedStatement.setLong(1, id);
        int result = preparedStatement.executeUpdate();
        System.out.println(result);
    }




}
