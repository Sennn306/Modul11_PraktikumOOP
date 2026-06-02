public class SaldoTidakMencukupiException extends Exception {
    public SaldoTidakMencukupiException(String message) {
        super(message);
    }

    public SaldoTidakMencukupiException(int kurang) {
        super("Uang kurang sebesar Rp" + kurang);
    }
}