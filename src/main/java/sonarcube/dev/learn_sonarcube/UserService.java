package sonarcube.dev.learn_sonarcube;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    // 코드스멜: 사용하지 않는 변수들
    private int unusedVar1 = 0;
    private String unusedVar2 = "test";

    public String findUser(String id) {
        // 버그: 항상 null 반환
        String result = null;

        try {
            // 코드스멜: 빈 catch 블록 (에러 무시)
        } catch (Exception e) {
            // 아무것도 안 함
        }

        return result;
    }

    // 코드스멜: 중복 메서드
    public String findUserById(String id) {
        String result = null;
        try {
        } catch (Exception e) {
        }
        return result;
    }

    public String findUserByName(String name) {
        String result = null;
        try {
        } catch (Exception e) {
        }
        return result;
    }
}{
}
