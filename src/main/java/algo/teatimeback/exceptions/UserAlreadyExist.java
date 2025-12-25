package algo.teatimeback.exceptions;

public class UserAlreadyExist extends RuntimeException {
    public UserAlreadyExist() {
        super("Пользователь с таким именем уже существует.");
    }
}
