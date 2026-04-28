import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByAge implements SortStrategy {
    @Override
    public void sort(List<User> users) {
        Collections.sort(users, Comparator.comparingInt(User::getAge));
    }
}