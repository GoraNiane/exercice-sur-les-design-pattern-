import java.util.List;

public class UserView {

    public void displayUsers(List<User> users) {
        System.out.println("\nListe des utilisateurs :");
        for (User user : users) {
            System.out.println(user);
        }
    }
}