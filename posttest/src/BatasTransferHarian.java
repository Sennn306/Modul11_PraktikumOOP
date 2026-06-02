public class BatasTransferHarian extends Exception {
    public BatasTransferHarian(String message) {
        super(message);
    }

    public BatasTransferHarian() {
        super("Batas transfer harian telah tercapai");
    }

}
