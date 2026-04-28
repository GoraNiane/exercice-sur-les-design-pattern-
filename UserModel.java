import java.util.ArrayList;
import java.util.List;

public class UserModel {
    private List<User> users = new ArrayList<>();
    private SortStrategy strategy; // 🔥 Strategy

    public void addUser(String name, int age) {
        users.add(new User(name, age));
    }

    public List<User> getUsers() {
        return users;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void sortUsers() {
        if (strategy != null) {
            strategy.sort(users);
        }
    }
}