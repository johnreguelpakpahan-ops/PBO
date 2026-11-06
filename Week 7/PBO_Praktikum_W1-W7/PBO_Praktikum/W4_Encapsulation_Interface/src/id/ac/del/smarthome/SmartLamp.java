package id.ac.del.smarthome;
public class SmartLamp implements Switchable, Connectable {
    private boolean nyala = false;
    private int kecerahan = 80;
    public void turnOn() { nyala = true; System.out.println("Lampu nyala (kecerahan " + kecerahan + "%)"); }
    public void turnOff() { nyala = false; System.out.println("Lampu mati"); }
    public void connectToWifi(String ssid, String ip) {
        if (!nyala) { System.out.println("Error: lampu masih mati, tidak bisa konek WiFi"); return; }
        System.out.println("Lampu terhubung ke " + ssid + " (" + ip + ")");
    }
}
