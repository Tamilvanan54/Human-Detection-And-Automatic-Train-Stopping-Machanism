import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;

public class Main {
    static { System.loadLibrary(Core.NATIVE_LIBRARY_NAME); }

    public static void main(String[] args) {
        VideoCapture camera = new VideoCapture(0); // Camera open panrom
        Detector detector = new Detector();
        Mat frame = new Mat();

        while (camera.read(frame)) {
            if (detector.detectHuman(frame)) {
                System.out.println("HUMAN DETECTED! STOPPING THE TRAIN...");
                stopTrain();
                break; // Train stop aanathum loop exit aagum
            } else {
                System.out.println("Track is Clear. Train is Moving...");
            }
        }
    }

    private static void stopTrain() {
        // Ippo 'Train Stopped' nu print panrom. 
        // Real-time la inga thaan Arduino-ku signal anupanum.
        System.out.println("Emergency Brakes Applied via Java Control.");
    }
}