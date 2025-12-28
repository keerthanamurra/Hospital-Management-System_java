package thread;

public class SavePatientThread extends Thread {

    @Override
    public void run() {
        try {
            // Simulate saving process
            Thread.sleep(1500);
            System.out.println("Patient data saved successfully (Thread)");
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
