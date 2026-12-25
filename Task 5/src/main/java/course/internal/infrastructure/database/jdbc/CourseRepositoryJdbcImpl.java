package course.internal.infrastructure.database.jdbc;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import java.util.List;

@Component
public class CourseRepositoryJdbcImpl implements CourseRepository {

    private final String SQL_FIND_ALL = "select * from course";
    private final String SQL_FIND_BY_ID = "select * from course where id = ?";
    private final String SQL_INSERT = "insert into course(title, description) values (?, ?)";

    private final JdbcTemplate jdbcTemplate;

    private final static RowMapper<Course> rowMapper = (row, rowNumber) -> new Course(
            row.getObject("id", Integer.class),
            row.getString("title"),
            row.getString("description")
    );

    public CourseRepositoryJdbcImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Course> findAll() {
        return jdbcTemplate.query(SQL_FIND_ALL, rowMapper);
    }

    @Override
    public Course findById(Integer id) {
        try {
            return jdbcTemplate.queryForObject(SQL_FIND_BY_ID, rowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Course course) {
        jdbcTemplate.update(SQL_INSERT, course.getTitle(), course.getDescription());
    }
}