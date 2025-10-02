import java.math.BigInteger;

public class ChysloLyuka {
    private BigInteger znachennya;
    private int nomer;

    ChysloLyuka(BigInteger v, int n) {
        znachennya = v;
        nomer = n;
    }

    public BigInteger otrymatuZnachennya() {
        return this.znachennya;
    }

    public BigInteger otrymatuKvadratZnachennya() {
        return this.znachennya.multiply(this.znachennya);
    }

    public int otrymatuNomer() {
        return this.nomer;
    }
}
