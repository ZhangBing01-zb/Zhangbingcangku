package com.example.attendance.dao;

/*import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;*/
import org.springframework.stereotype.Repository;

@Repository
public class StudentDao {

   /* @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insert(Student student) {
        String sql = "INSERT INTO student(student_id,name,class_name,age) VALUES (?,?,?,?)";
        jdbcTemplate.update(sql,
                student.getStudentId(),
                student.getName(),
                student.getClassName(),
                student.getAge());
    }*/

    public Student findById(String studentId) {
       try {
            String sql = "SELECT * FROM student WHERE student_id=?";
            return jdbcTemplate.queryForObject(sql,
                    new BeanPropertyRowMapper<>(Student.class),
                    studentId);
        } catch (Exception e) {
            return null;
        }
    }
}
