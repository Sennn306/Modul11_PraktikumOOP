public class AkunBank {
    private int nomorRekening;
    private int saldo;
    private int totalTransferHariIni;

    public AkunBank(int nomorRekening, int saldo) {
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
        this.totalTransferHariIni = 0;
    }

    public int getNomorRekening() {
        return nomorRekening;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public void setNomorRekening(int nomorRekening) {
        this.nomorRekening = nomorRekening;
    }

    public void tarikTunai(int nominal) throws SaldoTidakMencukupiException {

        if (nominal > saldo) {
            int kurang = nominal - saldo;
            throw new SaldoTidakMencukupiException(
                    "Saldo tidak cukup! Saldo Anda: Rp " + saldo +
                            ", butuh: Rp " + nominal);
        }

        saldo -= nominal;
        System.out.println("Tarik tunai Rp " + nominal + " berhasil!");
        System.out.println("Saldo saat ini: Rp " + saldo);
    }

    public void transfer(AkunBank tujuan, int nominal)
            throws SaldoTidakMencukupiException, BatasTransferHarian {

        if (nominal > saldo) {
            throw new SaldoTidakMencukupiException(
                    "Saldo tidak cukup! Saldo: Rp " + saldo +
                            ", Transfer: Rp " + nominal);
        }

        int BATAS_TRANSFER = 10000000;
        if (totalTransferHariIni + nominal > BATAS_TRANSFER) {
            int sisaLimit = BATAS_TRANSFER - totalTransferHariIni;
            throw new BatasTransferHarian(
                    "Transfer Rp " + nominal + " melebihi batas harian! " +
                            "Sisa limit: Rp " + sisaLimit);
        }

        // Eksekusi transfer
        saldo -= nominal;
        tujuan.saldo += nominal;
        totalTransferHariIni += nominal;

        System.out.println("Transfer Rp " + nominal + " ke rekening " +
                tujuan.getNomorRekening() + " berhasil!");
        System.out.println("   Saldo Anda: Rp " + saldo);
        System.out.println("   Total transfer hari ini: Rp " + totalTransferHariIni);
    }
}