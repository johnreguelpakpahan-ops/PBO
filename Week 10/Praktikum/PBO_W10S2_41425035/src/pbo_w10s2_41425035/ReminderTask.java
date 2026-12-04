import java.util.Timer;
import java.util.TimerTask;

public class ReminderTask {
    public static void main(String[] args) {
        System.out.println("Task scheduled.");

        Timer timer = new Timer();
        
        // Menjadwalkan tugas untuk dieksekusi setelah 15 detik (15000 ms)
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("Time's up!");
                timer.cancel(); // Menghentikan timer setelah tugas selesai
            }
        }, 15000); 
    }
}