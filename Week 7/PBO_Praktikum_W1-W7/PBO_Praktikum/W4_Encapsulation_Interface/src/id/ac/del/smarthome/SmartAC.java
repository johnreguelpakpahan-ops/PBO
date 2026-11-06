package id.ac.del.smarthome;
public class SmartAC implements Switchable, Connectable {
    private boolean nyala = false;
    private int suhu = 24;
    public void turnOn() { nyala = true; System.out.println("AC nyala (suhu " + suhu + " derajat)"); }
    public void turnOff() { nyala = false; System.out.println("AC mati"); }
    public void connectToWifi(String ssid, String ip) {
        if (!nyala) { System.out.println("Error: AC masih mati, tidak bisa konek WiFi"); return; }
        System.out.println("AC terhubung ke " + ssid + " (" + ip + ")");
    }
}
