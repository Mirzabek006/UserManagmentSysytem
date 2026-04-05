package pdp.uz.custom;

 public class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
    public static class UserNotFoundException extends Exception {
        public UserNotFoundException(String message) {
            super(message);
        }
    }
}
