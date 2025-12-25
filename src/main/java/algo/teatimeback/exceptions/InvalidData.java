package algo.teatimeback.exceptions;

public class InvalidData extends RuntimeException {
    public InvalidData(String message) {
        super("Неверные данные для запроса: " + message);
    }
}
