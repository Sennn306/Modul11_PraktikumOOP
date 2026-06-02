
public class KopiHabisException extends RuntimeException {

    public KopiHabisException() {
        super("Maaf, stok biji kopi habis atau tidak mencukupi!");
    }

    public KopiHabisException(String message) {
        super(message);
    }
}