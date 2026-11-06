package id.ac.del.rental;
// Versi refactor Kelas Interaktif: semua private + validasi + diskon via interface
public class VehicleRental {
    private String plateNumber;
    private double rentalRatePerDay;
    private int rentalDays;
    public VehicleRental(String plate, double rate) {
        if (plate == null || plate.isEmpty()) throw new IllegalArgumentException("Plat kosong");
        if (rate <= 0) throw new IllegalArgumentException("Tarif harus > 0");
        this.plateNumber = plate; this.rentalRatePerDay = rate;
    }
    public String getPlateNumber() { return plateNumber; }
    public void setRentalDays(int days) {
        if (days <= 0) { System.out.println("Hari sewa harus > 0 (ditolak: " + days + ")"); return; }
        rentalDays = days;
    }
    public double getTotalCost(Discountable d) { // polimorfisme lewat interface
        double total = rentalRatePerDay * rentalDays;
        return total - (d == null ? 0 : d.calculateDiscount(total));
    }
}
