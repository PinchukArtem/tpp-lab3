package ua.stu.tpp.lab3.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class AmpluaRepository {
    @Autowired private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> findAll() {
        return jdbcTemplate.queryForList("SELECT * FROM amplua ORDER BY id");
    }

    public Map<String, Object> findById(Long id) {
        return jdbcTemplate.queryForMap("SELECT * FROM amplua WHERE id = ?", id);
    }

    public void update(Long id, String name) {
        jdbcTemplate.update("UPDATE amplua SET name = ? WHERE id = ?", name, id);
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM sportsman WHERE amplua_id = ?", id);
        jdbcTemplate.update("DELETE FROM amplua WHERE id = ?", id);
    }

    public void add(String name) {
        jdbcTemplate.update("INSERT INTO amplua(name) VALUES (?)", name);
    }
}