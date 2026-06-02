public class UangKurangException extends Exception {
    public UangKurangException() {
        super("Maaf, uang kurang");
    }

    public UangKurangException(String message) {
        super(message);
    }
}
