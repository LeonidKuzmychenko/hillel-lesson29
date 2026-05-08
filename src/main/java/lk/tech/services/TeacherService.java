package lk.tech.services;

import lk.tech.model.TeacherEntity;
import lk.tech.repositories.TeacherRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class TeacherService {

    private final Connection connection;
    private final TeacherRepository repository;

    public TeacherService(Connection connection) {
        this.repository = new TeacherRepository(connection);
        this.connection = connection;
    }

    public List<TeacherEntity> findAll() throws SQLException {
        return repository.findAll();
    }

    public TeacherEntity findOne(Long id) throws SQLException {
        return repository.findOne(id);
    }

    public Optional<TeacherEntity> save(TeacherEntity teacher) throws SQLException {
        int savedIsolation = connection.getTransactionIsolation();
        boolean savedAutoCommit = connection.getAutoCommit();

        try {
            connection.setAutoCommit(false);
            connection.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
            repository.save(teacher);
            repository.save(teacher);
            repository.save(teacher);
            connection.commit();
            return Optional.of(teacher);
        }catch (SQLException e){
            connection.rollback();
        }
        finally {
            connection.setAutoCommit(savedAutoCommit);
            connection.setTransactionIsolation(savedIsolation);
        }
        return Optional.empty();
    }

    public void delete(Long id) throws SQLException {
        repository.delete(id);
    }
}
