// Overloading: nama sama, parameter beda
public class MesinTarif {
    public double hitungOngkir(double beratKg) { return beratKg * 10000; }
    public double hitungOngkir(double beratKg, double nilaiBarang) { return beratKg * 10000 + nilaiBarang * 0.01; } // + asuransi
    public double hitungOngkir(double beratKg, boolean kilat) { return beratKg * 10000 * (kilat ? 2 : 1); }
}
