import java.util.Timer;
import java.util.TimerTask;
import java.util.Date;

public class DateTimerApp {
    public static void main(String[] args) {
        System.out.println("Program started");
        Timer timer = new Timer();

        // Menjadwalkan tugas untuk dijalankan pertama kali setelah 0 detik,
        // dan diulang setiap 5 detik (5000 ms)
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Date now = new Date();
                System.out.println("Time started at: " + now);
                
                // Simulasi proses yang memakan waktu (misal 1 detik)
                // Ini hanya untuk memperjelas perbedaan waktu start dan finish
                try {
                    Thread.sleep(1000); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                Date finish = new Date();
                System.out.println("Time finished at: " + finish);
            }
        }, 0, 5000); // delay awal 0 ms, periode 5000 ms (5 detik)

        // Menghentikan program setelah beberapa saat (misal 20 detik)
        // agar output tidak terus-menerus keluar
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Program cancelled");
                timer.cancel();
                System.exit(0);
            }
        }, 20000); 
    }
}