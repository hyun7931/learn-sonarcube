package sonarcube.dev.learn_sonarcube;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {

    private List<String> users = new ArrayList<>();

    public void save(String user) {
        users.add(user);
    }

    public String findById(int id) {
        return users.get(id); // 테스트 코드 없음
    }

    public void delete(int id) {
        users.remove(id); // 테스트 코드 없음
    }
}
