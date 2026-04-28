public class Main {
    public static void main(String[] args) {
        UserModel model = new UserModel();
        UserView view = new UserView();
        UserController controller = new UserController(model, view);

        controller.addUser("Gora", 25);
        controller.addUser("Salimata", 20);
        controller.addUser("Adama", 30);

        System.out.println("\nTri par nom :");
        controller.sortByName();

        System.out.println("\nTri par âge :");
        controller.sortByAge();
    }
}