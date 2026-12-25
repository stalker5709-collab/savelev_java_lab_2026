package course.internal.infrastructure.database.jdbc;

import org.springframework.context.annotation.Primary;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class CourseRepositoryJdbcImpl implements CourseRepository {

    private static final String SQL_FIND_ALL = "select * from course";
    private static final String SQL_FIND_BY_ID = "select * from course where id = ?";

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Course> rowMapper = (row, rowNumber) -> new Course(
            row.getObject("ID", Integer.class),
            row.getString("TITLE"),
            row.getString("DESCRIPTION")
    );

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Course> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, rowMapper);
    }

    @Override
    public Optional<Course> findById(Integer id) {
        try {
            Course course = jdbcTemplate.queryForObject(SQL_FIND_BY_ID, rowMapper, id);
            return Optional.ofNullable(course);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }
}