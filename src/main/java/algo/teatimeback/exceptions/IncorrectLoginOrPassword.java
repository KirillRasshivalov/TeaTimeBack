package algo.teatimeback.exceptions;

public class IncorrectLoginOrPassword extends RuntimeException {
    public IncorrectLoginOrPassword() {
      super("Неверный логин или пароль.");
    }
}
