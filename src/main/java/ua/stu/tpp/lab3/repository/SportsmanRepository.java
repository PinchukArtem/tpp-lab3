package ua.stu.tpp.lab3.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class SportsmanRepository {
    @Autowired private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> findAllWithDetails() {
        String sql = """
            SELECT s.id, s.name, c.name as club_name, a.name as amplua_name 
            FROM sportsman s
            LEFT JOIN club c ON s.club_id = c.id
            LEFT JOIN amplua a ON s.amplua_id = a.id
            ORDER BY s.id
        """;
        return jdbcTemplate.queryForList(sql);
    }

    public Map<String, Object> findById(Long id) {
        return jdbcTemplate.queryForMap("SELECT * FROM sportsman WHERE id = ?", id);
    }

    public void update(Long id, String name, Long clubId, Long ampluaId) {
        jdbcTemplate.update("UPDATE sportsman SET name=?, club_id=?, amplua_id=? WHERE id=?", 
                            name, clubId, ampluaId, id);
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM sportsman WHERE id = ?", id);
    }

    public void add(String name, Long clubId, Long ampluaId) {
        jdbcTemplate.update("INSERT INTO sportsman(name, club_id, amplua_id) VALUES (?, ?, ?)", 
                            name, clubId, ampluaId);
    }
}