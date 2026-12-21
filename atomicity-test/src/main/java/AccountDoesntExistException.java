package cls;

class AccountDoesntExistException extends RuntimeException {
    public AccountDoesntExistException(String message) {
        super(message);
    }
}