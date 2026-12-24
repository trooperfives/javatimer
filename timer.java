import java.util.Scanner;

public class timer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Set your timer in minutes: ");
        int totalMinutes = scanner.nextInt();
        int totalSeconds = totalMinutes * 60;
        
        while (totalSeconds > 0) {
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;

            System.out.printf("%02d:%02d\r", minutes, seconds);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            totalSeconds--;
        }

        System.out.println("Timer is done.");

        scanner.close();
    }
}