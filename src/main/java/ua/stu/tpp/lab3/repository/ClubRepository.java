package ua.stu.tpp.lab3.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class ClubRepository {
    @Autowired private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> findAll() {
        return jdbcTemplate.queryForList("SELECT * FROM club ORDER BY id");
    }

    public void add(String name) {
        jdbcTemplate.update("INSERT INTO club(name) VALUES (?)", name);
    }
    
    public Map<String, Object> findById(Long id) {
        return jdbcTemplate.queryForMap("SELECT * FROM club WHERE id = ?", id);
    }

    public void update(Long id, String name) {
        jdbcTemplate.update("UPDATE club SET name = ? WHERE id = ?", name, id);
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM sportsman WHERE club_id = ?", id);
        jdbcTemplate.update("DELETE FROM club WHERE id = ?", id);
    }
}