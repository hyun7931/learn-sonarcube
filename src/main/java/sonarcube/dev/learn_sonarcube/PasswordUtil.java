package sonarcube.dev.learn_sonarcube;

import org.springframework.stereotype.Component;

import java.io.FileWriter;
import java.security.MessageDigest;

@Component
public class PasswordUtil {

    // 취약점: 하드코딩 크리덴셜
    private static final String SECRET_KEY = "mySecretKey123";
    private static final String DB_PASSWORD = "root1234";

    // 취약점: 약한 암호화 알고리즘
    public String encrypt(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5"); // MD5는 취약
        md.update(password.getBytes());
        return new String(md.digest());
    }

    // 버그: 리소스 닫지 않음
    public void writeLog(String log) throws Exception {
        FileWriter fw = new FileWriter("app.log", true); // 닫지 않음
        fw.write(log);
        // fw.close() 없음
    }
}