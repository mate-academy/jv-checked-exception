package core.basesyntax;

public class UserService {

    private PasswordValidator passwordValidator;

    public UserService() {
        this.passwordValidator = new PasswordValidator();
    }

    public void registerUser(User user) {
        try {
            passwordValidator.validate(
                    user.getPassword(),
                    user.getRepeatPassword()
            );
            saveUser(user);
        } catch (PasswordValidationException e) {
            System.out.println("Your passwords are incorrect. Try again.");
        }
    }

    public void saveUser(User user) {
        System.out.println("User " + user + " was saved to database!!!");
    }
}
