public class UserController {
    private UserModel model;
    private UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
    }

    public void addUser(String name, int age) {
        model.addUser(name, age);
        updateView();
    }

    public void sortByName() {
        model.setStrategy(new SortByName()); // 🔥 Strategy
        model.sortUsers();
        updateView();
    }

    public void sortByAge() {
        model.setStrategy(new SortByAge()); // 🔥 Strategy
        model.sortUsers();
        updateView();
    }

    public void updateView() {
        view.displayUsers(model.getUsers());
    }
}