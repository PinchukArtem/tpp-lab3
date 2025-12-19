package ua.stu.tpp.lab3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/club")
public class ClubController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Небезпечний метод (SQL Injection)
    @PostMapping("/unsafe")
    public String createClubUnsafe(@RequestParam String name) {
        // УВАГА! Вразливість: ми просто "склеюємо" рядок SQL запиту.
        // Зловмисник може передати сюди частину SQL коду.
        String sql = "INSERT INTO club(name) VALUES ('" + name + "')";
        
        System.out.println("Executing SQL: " + sql); // Вивід у консоль для перевірки
        jdbcTemplate.execute(sql);
        
        return "Club created (UNSAFE): " + name;
    }

    //  Безпечний метод (Захист)
    @PostMapping("/safe")
    public String createClubSafe(@RequestParam String name) {
        // ЗАХИСТ: Використовуємо PreparedStatement (знак питання ?)
        // База даних сама екранує спецсимволи.
        String sql = "INSERT INTO club(name) VALUES (?)";
        
        jdbcTemplate.update(sql, name);
        
        return "Club created (SAFE): " + name;
    }
}