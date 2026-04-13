package sonarcube.dev.learn_sonarcube;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    // 취약점: 하드코딩된 비밀번호
    private static final String ADMIN_PASSWORD = "admin1234";

    private String id;
    // 취약점: SQL Injection 가능
    private String query = "SELECT * FROM users WHERE id = " + id;

    @GetMapping("/{id}")
    public String getUser(@PathVariable String id) {
        // 버그: null 반환 가능성 무시
        UserService service = null;
        return service.findUser(id);  // NullPointerException 확정
    }

    // 코드스멜: 메서드가 너무 많은 일을 함
    @PostMapping
    public String createUser(@RequestBody Map<String, Object> body) {
        String name = (String) body.get("name");
        String email = (String) body.get("email");
        String password = (String) body.get("password");

        if (name == null) { return "error"; }
        if (email == null) { return "error"; }
        if (password == null) { return "error"; }
        if (name.isEmpty()) { return "error"; }
        if (email.isEmpty()) { return "error"; }
        // 중복 코드 계속...

        System.out.println("password: " + password); // 취약점: 비밀번호 로그 출력
        return "ok";
    }
}